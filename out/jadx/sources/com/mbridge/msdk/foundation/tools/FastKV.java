package com.mbridge.msdk.foundation.tools;

import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: loaded from: classes8.dex */
public class FastKV {
    static final int ASYNC_BLOCKING = 1;
    private static final String A_SUFFIX = ".kva";
    private static final int BASE_GC_BYTES_THRESHOLD = 4096;
    private static final int BASE_GC_KEYS_THRESHOLD = 80;
    private static final String BOTH_FILES_ERROR = "both files error";
    private static final String B_SUFFIX = ".kvb";
    private static final String C_SUFFIX = ".kvc";
    private static final int DATA_SIZE_LIMIT = 536870912;
    private static final int DATA_START = 12;
    private static final int DOUBLE_LIMIT;
    private static final byte[] EMPTY_ARRAY = new byte[0];
    static final String GC_FINISH = "gc finish";
    private static final int INTERNAL_LIMIT = 2048;
    private static final String MAP_FAILED = "map failed";
    static final int NON_BLOCKING = 0;
    private static final String OPEN_FILE_FAILED = "open file failed";
    private static final int PAGE_SIZE;
    private static final String PARSE_DATA_FAILED = "parse dara failed";
    static final int SYNC_BLOCKING = 2;
    private static final String TEMP_SUFFIX = ".tmp";
    static final String TRUNCATE_FINISH = "truncate finish";
    private static final int TRUNCATE_THRESHOLD;
    private static final int[] TYPE_SIZE;
    private MappedByteBuffer aBuffer;
    private FileChannel aChannel;
    private MappedByteBuffer bBuffer;
    private FileChannel bChannel;
    private long checksum;
    private int dataEnd;
    private final Map<String, InterfaceC16473a> encoderMap;
    private C16519q fastBuffer;
    private int invalidBytes;
    private final String name;
    private final String path;
    private int removeStart;
    private boolean sizeChanged;
    private String tempExternalName;
    private int updateSize;
    private int updateStart;
    private int writingMode;
    private final Map<String, C16509g.b> data = new HashMap();
    private final Executor executor = new ExecutorC16522t();
    private final ArrayList<C16475c> invalids = new ArrayList<>();
    private final InterfaceC16474b logger = C16520r.f123641b;
    private boolean autoCommit = true;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder {
        private static final Map<String, FastKV> INSTANCE_MAP = new ConcurrentHashMap();
        private InterfaceC16473a[] encoders;
        private final String name;
        private final String path;
        private int writingMode = 0;

        public Builder(String str, String str2) {
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("path is empty");
            }
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            if (!str.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                str = str + '/';
            }
            this.path = str;
            this.name = str2;
        }

        public Builder asyncBlocking() {
            this.writingMode = 1;
            return this;
        }

        public Builder blocking() {
            this.writingMode = 2;
            return this;
        }

        public FastKV build() {
            String str = this.path + this.name;
            Map<String, FastKV> map = INSTANCE_MAP;
            FastKV fastKV = map.get(str);
            if (fastKV == null) {
                synchronized (Builder.class) {
                    try {
                        fastKV = map.get(str);
                        if (fastKV == null) {
                            fastKV = new FastKV(this.path, this.name, this.encoders, this.writingMode);
                            map.put(str, fastKV);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return fastKV;
        }

        public Builder encoder(InterfaceC16473a[] interfaceC16473aArr) {
            this.encoders = interfaceC16473aArr;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.FastKV$a */
    /* JADX INFO: loaded from: classes13.dex */
    public interface InterfaceC16473a<T> {
        /* JADX INFO: renamed from: a */
        T mo112856a(byte[] bArr, int i3, int i4);

        /* JADX INFO: renamed from: a */
        String mo112857a();

        /* JADX INFO: renamed from: a */
        byte[] mo112858a(T t2);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.FastKV$b */
    /* JADX INFO: loaded from: classes5.dex */
    public interface InterfaceC16474b {
        /* JADX INFO: renamed from: a */
        void mo112859a(String str, Exception exc);

        /* JADX INFO: renamed from: a */
        void mo112860a(String str, String str2);

        /* JADX INFO: renamed from: b */
        void mo112861b(String str, Exception exc);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.FastKV$c */
    private static class C16475c implements Comparable<C16475c> {

        /* JADX INFO: renamed from: a */
        int f123448a;

        /* JADX INFO: renamed from: b */
        int f123449b;

        C16475c(int i3, int i4) {
            this.f123449b = i3;
            this.f123448a = i4;
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(C16475c c16475c) {
            return this.f123449b - c16475c.f123449b;
        }
    }

    static {
        int iM113102a = C16501ar.m113102a();
        PAGE_SIZE = iM113102a;
        int iMax = Math.max(iM113102a << 1, Http2.INITIAL_MAX_FRAME_SIZE);
        DOUBLE_LIMIT = iMax;
        TRUNCATE_THRESHOLD = iMax << 1;
        TYPE_SIZE = new int[]{0, 1, 4, 4, 8, 8};
    }

    FastKV(String str, String str2, InterfaceC16473a[] interfaceC16473aArr, int i3) {
        this.path = str;
        this.name = str2;
        this.writingMode = i3;
        HashMap map = new HashMap();
        map.put("StringSet", C16498ao.f123568a);
        if (interfaceC16473aArr != null && interfaceC16473aArr.length > 0) {
            for (InterfaceC16473a interfaceC16473a : interfaceC16473aArr) {
                String strMo112857a = interfaceC16473a.mo112857a();
                if (map.containsKey(strMo112857a)) {
                    error("duplicate encoder tag:" + strMo112857a);
                } else {
                    map.put(strMo112857a, interfaceC16473a);
                }
            }
        }
        this.encoderMap = map;
        loadData();
    }

    private void addObject(String str, Object obj, byte[] bArr, byte b3) {
        Object obj2;
        int length;
        C16509g.b aVar;
        int iSaveArray = saveArray(str, bArr, b3);
        if (iSaveArray != 0) {
            String str2 = this.tempExternalName;
            boolean z2 = str2 != null;
            if (z2) {
                this.tempExternalName = null;
                obj2 = str2;
                length = 32;
            } else {
                obj2 = obj;
                length = bArr.length;
            }
            if (b3 == 6) {
                aVar = new C16509g.i(this.updateStart, iSaveArray, (String) obj2, length, z2);
            } else {
                aVar = b3 == 7 ? new C16509g.a(this.updateStart, iSaveArray, obj2, length, z2) : new C16509g.h(this.updateStart, iSaveArray, obj2, length, z2);
            }
            this.data.put(str, aVar);
            updateChange();
        }
    }

    private void addOrUpdate(String str, Object obj, byte[] bArr, C16509g.j jVar, byte b3) {
        if (jVar == null) {
            addObject(str, obj, bArr, b3);
        } else if (jVar.f123620b || jVar.f123623e != bArr.length) {
            updateObject(str, obj, bArr, jVar);
        } else {
            updateBytes(jVar.f123614a, bArr);
            jVar.f123622d = obj;
        }
        checkIfCommit();
    }

    private int bytesThreshold() {
        int i3 = this.dataEnd;
        if (i3 <= 16384) {
            return 4096;
        }
        return i3 <= 65536 ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
    }

    private void checkGC() {
        if (this.invalidBytes < (bytesThreshold() << 1)) {
            if (this.invalids.size() < (this.dataEnd < 16384 ? 80 : 160)) {
                return;
            }
        }
        m112855gc(0);
    }

    private void checkIfCommit() {
        if (this.writingMode == 0 || !this.autoCommit) {
            return;
        }
        commitToCFile();
    }

    private void checkKey(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    private void checkKeySize(int i3) {
        if (i3 > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    private void checkValueSize(int i3, boolean z2) {
        if (z2) {
            if (i3 != 32) {
                throw new IllegalStateException("name size not match");
            }
        } else if (i3 < 0 || i3 >= 2048) {
            throw new IllegalStateException("value size out of bound");
        }
    }

    private void clearData() {
        this.dataEnd = 12;
        this.checksum = 0L;
        clearInvalid();
        this.data.clear();
        C16519q c16519q = this.fastBuffer;
        if (c16519q == null || c16519q.f123637a.length != PAGE_SIZE) {
            this.fastBuffer = new C16519q(PAGE_SIZE);
        } else {
            c16519q.m113164b(0, 0);
            this.fastBuffer.m113158a(4, 0L);
        }
    }

    private void clearInvalid() {
        this.invalidBytes = 0;
        this.invalids.clear();
    }

    private boolean commitToCFile() {
        int i3 = this.writingMode;
        if (i3 == 1) {
            this.executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.FastKV.1
                @Override // java.lang.Runnable
                public final void run() {
                    FastKV.this.writeToCFile();
                }
            });
        } else if (i3 == 2) {
            return writeToCFile();
        }
        return true;
    }

    private void copyBuffer(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i3) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.bBuffer ? this.bChannel : this.aChannel).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.bBuffer) {
                    this.bBuffer = map;
                } else {
                    this.aBuffer = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e3) {
                error(e3);
                toBlockingMode();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i3);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    private void countInvalid(int i3, int i4) {
        this.invalidBytes += i4 - i3;
        this.invalids.add(new C16475c(i3, i4));
    }

    private void deleteCFiles() {
        try {
            C16501ar.m113104a(new File(this.path, this.name + C_SUFFIX));
            C16501ar.m113104a(new File(this.path, this.name + TEMP_SUFFIX));
        } catch (Exception e3) {
            error(e3);
        }
    }

    private void ensureSize(int i3) {
        int length = this.fastBuffer.f123637a.length;
        int i4 = this.dataEnd + i3;
        if (i4 >= length) {
            int i5 = this.invalidBytes;
            if (i5 > i3 && i5 > bytesThreshold()) {
                m112855gc(i3);
                return;
            }
            int newCapacity = getNewCapacity(length, i4);
            byte[] bArr = new byte[newCapacity];
            System.arraycopy(this.fastBuffer.f123637a, 0, bArr, 0, this.dataEnd);
            this.fastBuffer.f123637a = bArr;
            if (this.writingMode == 0) {
                try {
                    FileChannel fileChannel = this.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j3 = newCapacity;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j3);
                    this.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j3);
                    this.bBuffer = map2;
                    map2.order(byteOrder);
                } catch (IOException e3) {
                    error(new Exception(MAP_FAILED, e3));
                    this.fastBuffer.m113164b(0, this.dataEnd - 12);
                    this.fastBuffer.m113158a(4, this.checksum);
                    toBlockingMode();
                }
            }
        }
    }

    private void error(Exception exc) {
        InterfaceC16474b interfaceC16474b = this.logger;
        if (interfaceC16474b != null) {
            interfaceC16474b.mo112859a(this.name, exc);
        }
    }

    private void error(String str) {
        InterfaceC16474b interfaceC16474b = this.logger;
        if (interfaceC16474b != null) {
            interfaceC16474b.mo112859a(this.name, new Exception(str));
        }
    }

    private void fastPutString(String str, String str2, C16509g.i iVar) {
        int iM113152a = C16519q.m113152a(str2);
        if (iVar == null) {
            int iM113152a2 = C16519q.m113152a(str);
            checkKeySize(iM113152a2);
            int i3 = iM113152a2 + 4;
            this.updateSize = i3 + iM113152a;
            preparePutBytes();
            this.fastBuffer.m113157a((byte) 6);
            putKey(str, iM113152a2);
            putStringValue(str2, iM113152a);
            Map<String, C16509g.b> map = this.data;
            int i4 = this.updateStart;
            map.put(str, new C16509g.i(i4, i4 + i3, str2, iM113152a, false));
            updateChange();
        } else {
            int i5 = iVar.f123614a;
            int i6 = i5 - iVar.f123621c;
            int i7 = iVar.f123623e;
            boolean z2 = false;
            String str3 = null;
            if (i7 == iM113152a) {
                this.checksum ^= this.fastBuffer.m113155a(i5, i7);
                if (iM113152a == str2.length()) {
                    str2.getBytes(0, iM113152a, this.fastBuffer.f123637a, iVar.f123614a);
                } else {
                    C16519q c16519q = this.fastBuffer;
                    c16519q.f123638b = iVar.f123614a;
                    c16519q.m113165b(str2);
                }
                this.updateStart = iVar.f123614a;
                this.updateSize = iM113152a;
            } else {
                this.updateSize = i6 + iM113152a;
                preparePutBytes();
                this.fastBuffer.m113157a((byte) 6);
                int i8 = i6 - 3;
                C16519q c16519q2 = this.fastBuffer;
                byte[] bArr = c16519q2.f123637a;
                System.arraycopy(bArr, iVar.f123621c + 1, bArr, c16519q2.f123638b, i8);
                this.fastBuffer.f123638b += i8;
                putStringValue(str2, iM113152a);
                remove((byte) 6, iVar.f123621c, iVar.f123614a + iVar.f123623e);
                str3 = iVar.f123620b ? (String) iVar.f123622d : null;
                iVar.f123620b = false;
                int i9 = this.updateStart;
                iVar.f123621c = i9;
                iVar.f123614a = i9 + i6;
                iVar.f123623e = iM113152a;
                z2 = true;
            }
            iVar.f123622d = str2;
            updateChange();
            if (z2) {
                checkGC();
            }
            if (str3 != null) {
                C16501ar.m113104a(new File(this.path + this.name, str3));
            }
        }
        checkIfCommit();
    }

    private byte[] getArrayFromFile(C16509g.a aVar) {
        try {
            byte[] bArrM113108b = C16501ar.m113108b(new File(this.path + this.name, (String) aVar.f123622d));
            return bArrM113108b != null ? bArrM113108b : EMPTY_ARRAY;
        } catch (Exception e3) {
            error(e3);
            return EMPTY_ARRAY;
        }
    }

    private int getNewCapacity(int i3, int i4) {
        if (i4 > 536870912) {
            throw new IllegalStateException("data size out of limit");
        }
        int i5 = PAGE_SIZE;
        if (i4 <= i5) {
            return i5;
        }
        while (i3 < i4) {
            int i6 = DOUBLE_LIMIT;
            i3 = i3 <= i6 ? i3 << 1 : i3 + i6;
        }
        return i3;
    }

    private Object getObjectFromFile(C16509g.h hVar) {
        try {
            byte[] bArrM113108b = C16501ar.m113108b(new File(this.path + this.name, (String) hVar.f123622d));
            if (bArrM113108b == null) {
                warning(new Exception("Read object data failed"));
                return null;
            }
            int i3 = bArrM113108b[0] & 255;
            String str = new String(bArrM113108b, 1, i3, StandardCharsets.UTF_8);
            InterfaceC16473a interfaceC16473a = this.encoderMap.get(str);
            if (interfaceC16473a != null) {
                int i4 = i3 + 1;
                return interfaceC16473a.mo112856a(bArrM113108b, i4, bArrM113108b.length - i4);
            }
            warning(new Exception("No encoder for tag:" + str));
            return null;
        } catch (Exception e3) {
            error(e3);
            return null;
        }
    }

    private String getStringFromFile(C16509g.i iVar) {
        try {
            byte[] bArrM113108b = C16501ar.m113108b(new File(this.path + this.name, (String) iVar.f123622d));
            if (bArrM113108b != null && bArrM113108b.length != 0) {
                return new String(bArrM113108b, StandardCharsets.UTF_8);
            }
            return "";
        } catch (Exception e3) {
            error(e3);
        }
        return "";
    }

    private void info(String str) {
        InterfaceC16474b interfaceC16474b = this.logger;
        if (interfaceC16474b != null) {
            interfaceC16474b.mo112860a(this.name, str);
        }
    }

    private boolean isABFileEqual() {
        C16519q c16519q = new C16519q(this.dataEnd);
        this.bBuffer.rewind();
        this.bBuffer.get(c16519q.f123637a, 0, this.dataEnd);
        byte[] bArr = this.fastBuffer.f123637a;
        byte[] bArr2 = c16519q.f123637a;
        for (int i3 = 0; i3 < this.dataEnd; i3++) {
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    private synchronized void loadData() {
        try {
            long jNanoTime = System.nanoTime();
            if (!loadFromCFile() && this.writingMode == 0) {
                loadFromABFile();
            }
            if (this.fastBuffer == null) {
                this.fastBuffer = new C16519q(PAGE_SIZE);
            }
            if (this.logger != null) {
                info("loading finish, data len:" + this.dataEnd + ", get keys:" + this.data.size() + ", use time:" + ((System.nanoTime() - jNanoTime) / 1000000) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void loadFromABFile() {
        FastKV fastKV = this;
        File file = new File(fastKV.path, fastKV.name + A_SUFFIX);
        File file2 = new File(fastKV.path, fastKV.name + B_SUFFIX);
        try {
            if (C16501ar.m113109c(file) && C16501ar.m113109c(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long length = randomAccessFile.length();
                long length2 = randomAccessFile2.length();
                fastKV.aChannel = randomAccessFile.getChannel();
                fastKV.bChannel = randomAccessFile2.getChannel();
                try {
                    FileChannel fileChannel = fastKV.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : PAGE_SIZE);
                    fastKV.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = fastKV.bChannel.map(mapMode, 0L, length2 > 0 ? length2 : PAGE_SIZE);
                    fastKV.bBuffer = map2;
                    map2.order(byteOrder);
                    fastKV.fastBuffer = new C16519q(fastKV.aBuffer.capacity());
                    if (length == 0 && length2 == 0) {
                        fastKV.dataEnd = 12;
                        return;
                    }
                    int i3 = fastKV.aBuffer.getInt();
                    long j3 = fastKV.aBuffer.getLong();
                    int i4 = fastKV.bBuffer.getInt();
                    long j4 = fastKV.bBuffer.getLong();
                    if (i3 >= 0) {
                        if (i3 <= length - 12) {
                            fastKV = this;
                            fastKV.dataEnd = i3 + 12;
                            fastKV.aBuffer.rewind();
                            fastKV.aBuffer.get(fastKV.fastBuffer.f123637a, 0, fastKV.dataEnd);
                            if (j3 == fastKV.fastBuffer.m113155a(12, i3) && parseData() == 0) {
                                fastKV.checksum = j3;
                                if (length == length2 && isABFileEqual()) {
                                    return;
                                }
                                fastKV.warning(new Exception("B file error"));
                                fastKV.copyBuffer(fastKV.aBuffer, fastKV.bBuffer, fastKV.dataEnd);
                                return;
                            }
                        } else {
                            fastKV = this;
                        }
                    }
                    if (i4 >= 0 && i4 <= length2 - 12) {
                        fastKV.data.clear();
                        clearInvalid();
                        fastKV.dataEnd = i4 + 12;
                        if (fastKV.fastBuffer.f123637a.length != fastKV.bBuffer.capacity()) {
                            fastKV.fastBuffer = new C16519q(fastKV.bBuffer.capacity());
                        }
                        fastKV.bBuffer.rewind();
                        fastKV.bBuffer.get(fastKV.fastBuffer.f123637a, 0, fastKV.dataEnd);
                        if (j4 == fastKV.fastBuffer.m113155a(12, i4) && parseData() == 0) {
                            fastKV.warning(new Exception("A file error"));
                            fastKV.copyBuffer(fastKV.bBuffer, fastKV.aBuffer, fastKV.dataEnd);
                            fastKV.checksum = j4;
                            return;
                        }
                    }
                    fastKV.error(BOTH_FILES_ERROR);
                    resetData();
                    return;
                } catch (IOException e3) {
                    fastKV.error(e3);
                    toBlockingMode();
                    fastKV.tryBlockingIO(file, file2);
                    return;
                }
            }
            fastKV.error(new Exception(OPEN_FILE_FAILED));
            toBlockingMode();
        } catch (Exception e4) {
            fastKV.error(e4);
            clearData();
            toBlockingMode();
        }
    }

    private boolean loadFromCFile() {
        File file = new File(this.path, this.name + C_SUFFIX);
        File file2 = new File(this.path, this.name + TEMP_SUFFIX);
        boolean z2 = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (!loadWithBlockingIO(file)) {
                    clearData();
                    deleteCFiles();
                    return false;
                }
                if (this.writingMode != 0) {
                    return false;
                }
                if (!writeToABFile(this.fastBuffer)) {
                    this.writingMode = 1;
                    return false;
                }
                info("recover from c file");
                try {
                    deleteCFiles();
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                    error(e);
                    return z2;
                }
            }
            if (this.writingMode == 0) {
                return false;
            }
            File file3 = new File(this.path, this.name + A_SUFFIX);
            File file4 = new File(this.path, this.name + B_SUFFIX);
            if (!file3.exists() || !file4.exists()) {
                return false;
            }
            tryBlockingIO(file3, file4);
            return false;
        } catch (Exception e4) {
            e = e4;
        }
    }

    private boolean loadWithBlockingIO(File file) throws IOException {
        long length = file.length();
        if (length != 0 && length <= 536870912) {
            int i3 = (int) length;
            int newCapacity = getNewCapacity(PAGE_SIZE, i3);
            C16519q c16519q = this.fastBuffer;
            if (c16519q == null || c16519q.f123637a.length != newCapacity) {
                c16519q = new C16519q(new byte[newCapacity]);
                this.fastBuffer = c16519q;
            } else {
                c16519q.f123638b = 0;
            }
            C16501ar.m113105a(file, c16519q.f123637a, i3);
            int iM113166c = c16519q.m113166c();
            long jM113162b = c16519q.m113162b();
            this.dataEnd = iM113166c + 12;
            if (iM113166c >= 0 && iM113166c <= i3 - 12 && jM113162b == c16519q.m113155a(12, iM113166c) && parseData() == 0) {
                this.checksum = jM113162b;
                return true;
            }
        }
        return false;
    }

    private void mergeInvalids() {
        int size = this.invalids.size() - 1;
        C16475c c16475c = this.invalids.get(size);
        while (size > 0) {
            int i3 = size - 1;
            C16475c c16475c2 = this.invalids.get(i3);
            if (c16475c.f123449b == c16475c2.f123448a) {
                c16475c2.f123448a = c16475c.f123448a;
                this.invalids.remove(size);
            }
            c16475c = c16475c2;
            size = i3;
        }
    }

    private int parseData() {
        Object objM113156a;
        C16519q c16519q = this.fastBuffer;
        c16519q.f123638b = 12;
        while (true) {
            try {
                int i3 = c16519q.f123638b;
                int i4 = this.dataEnd;
                if (i3 >= i4) {
                    if (i3 == i4) {
                        return 0;
                    }
                    warning(new Exception(PARSE_DATA_FAILED));
                    return -1;
                }
                byte bM113154a = c16519q.m113154a();
                byte b3 = (byte) (bM113154a & Utf8.REPLACEMENT_BYTE);
                boolean z2 = true;
                if (b3 < 1 || b3 > 8) {
                    throw new Exception(PARSE_DATA_FAILED);
                }
                int iM113154a = c16519q.m113154a() & 255;
                if (bM113154a < 0) {
                    c16519q.f123638b += iM113154a;
                    int iM113167d = b3 <= 5 ? TYPE_SIZE[b3] : c16519q.m113167d() & 65535;
                    C16519q c16519q2 = this.fastBuffer;
                    int i5 = c16519q2.f123638b + iM113167d;
                    c16519q2.f123638b = i5;
                    countInvalid(i3, i5);
                } else {
                    String strM113156a = c16519q.m113156a(iM113154a);
                    int i6 = c16519q.f123638b;
                    if (b3 > 5) {
                        int iM113167d2 = 65535 & c16519q.m113167d();
                        if ((bM113154a & 64) == 0) {
                            z2 = false;
                        }
                        checkValueSize(iM113167d2, z2);
                        if (b3 == 6) {
                            this.data.put(strM113156a, new C16509g.i(i3, i6 + 2, c16519q.m113156a(iM113167d2), iM113167d2, z2));
                        } else if (b3 == 7) {
                            if (z2) {
                                objM113156a = c16519q.m113156a(iM113167d2);
                            } else {
                                objM113156a = new byte[iM113167d2];
                                System.arraycopy(c16519q.f123637a, c16519q.f123638b, objM113156a, 0, iM113167d2);
                                c16519q.f123638b += iM113167d2;
                            }
                            this.data.put(strM113156a, new C16509g.a(i3, i6 + 2, objM113156a, iM113167d2, z2));
                        } else if (z2) {
                            this.data.put(strM113156a, new C16509g.h(i3, i6 + 2, c16519q.m113156a(iM113167d2), iM113167d2, true));
                        } else {
                            int iM113154a2 = c16519q.m113154a() & 255;
                            String strM113156a2 = c16519q.m113156a(iM113154a2);
                            InterfaceC16473a interfaceC16473a = this.encoderMap.get(strM113156a2);
                            int i7 = iM113167d2 - (iM113154a2 + 1);
                            if (i7 < 0) {
                                throw new Exception(PARSE_DATA_FAILED);
                            }
                            if (interfaceC16473a != null) {
                                try {
                                    Object objMo112856a = interfaceC16473a.mo112856a(c16519q.f123637a, c16519q.f123638b, i7);
                                    if (objMo112856a != null) {
                                        this.data.put(strM113156a, new C16509g.h(i3, i6 + 2, objMo112856a, iM113167d2, false));
                                    }
                                } catch (Exception e3) {
                                    error(e3);
                                }
                            } else {
                                error("object with tag: " + strM113156a2 + " without encoder");
                            }
                            c16519q.f123638b += i7;
                        }
                    } else if (b3 == 1) {
                        this.data.put(strM113156a, new C16509g.c(i6, c16519q.m113154a() == 1));
                    } else if (b3 == 2) {
                        this.data.put(strM113156a, new C16509g.f(i6, c16519q.m113166c()));
                    } else if (b3 == 3) {
                        this.data.put(strM113156a, new C16509g.e(i6, Float.intBitsToFloat(c16519q.m113166c())));
                    } else if (b3 != 4) {
                        this.data.put(strM113156a, new C16509g.d(i6, Double.longBitsToDouble(c16519q.m113162b())));
                    } else {
                        this.data.put(strM113156a, new C16509g.g(i6, c16519q.m113162b()));
                    }
                }
            } catch (Exception e4) {
                warning(e4);
                return -1;
            }
        }
    }

    private void preparePutBytes() {
        ensureSize(this.updateSize);
        int i3 = this.dataEnd;
        this.updateStart = i3;
        this.dataEnd = this.updateSize + i3;
        this.fastBuffer.f123638b = i3;
        this.sizeChanged = true;
    }

    private void putKey(String str, int i3) {
        this.fastBuffer.m113157a((byte) i3);
        if (i3 != str.length()) {
            this.fastBuffer.m113165b(str);
            return;
        }
        C16519q c16519q = this.fastBuffer;
        str.getBytes(0, i3, c16519q.f123637a, c16519q.f123638b);
        this.fastBuffer.f123638b += i3;
    }

    private void putStringValue(String str, int i3) {
        this.fastBuffer.m113160a((short) i3);
        if (i3 != str.length()) {
            this.fastBuffer.m113165b(str);
        } else {
            C16519q c16519q = this.fastBuffer;
            str.getBytes(0, i3, c16519q.f123637a, c16519q.f123638b);
        }
    }

    private void remove(byte b3, int i3, int i4) {
        countInvalid(i3, i4);
        byte b4 = (byte) (b3 | (-128));
        byte[] bArr = this.fastBuffer.f123637a;
        this.checksum = ((((long) (bArr[i3] ^ b4)) & 255) << ((i3 & 7) << 3)) ^ this.checksum;
        bArr[i3] = b4;
        this.removeStart = i3;
    }

    private void resetBuffer(MappedByteBuffer mappedByteBuffer) throws IOException {
        int iCapacity = mappedByteBuffer.capacity();
        int i3 = PAGE_SIZE;
        if (iCapacity != i3) {
            FileChannel fileChannel = mappedByteBuffer == this.aBuffer ? this.aChannel : this.bChannel;
            fileChannel.truncate(i3);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, i3);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.aBuffer) {
                this.aBuffer = map;
            } else {
                this.bBuffer = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, 0);
        mappedByteBuffer.putLong(4, 0L);
    }

    private void resetData() {
        if (this.writingMode == 0) {
            try {
                resetBuffer(this.aBuffer);
                resetBuffer(this.bBuffer);
            } catch (IOException unused) {
                toBlockingMode();
            }
        }
        clearData();
        C16501ar.m113104a(new File(this.path + this.name));
    }

    private int saveArray(String str, byte[] bArr, byte b3) {
        this.tempExternalName = null;
        if (bArr.length < 2048) {
            return wrapArray(str, bArr, b3);
        }
        info("large value, key: " + str + ", size: " + bArr.length);
        String strM113107b = C16501ar.m113107b();
        if (!C16501ar.m113106a(new File(this.path + this.name, strM113107b), bArr)) {
            error("save large value failed");
            return 0;
        }
        this.tempExternalName = strM113107b;
        byte[] bArr2 = new byte[32];
        strM113107b.getBytes(0, 32, bArr2, 0);
        return wrapArray(str, bArr2, (byte) (b3 | 64));
    }

    private long shiftCheckSum(long j3, int i3) {
        int i4 = (i3 & 7) << 3;
        return (j3 >>> (64 - i4)) | (j3 << i4);
    }

    private void syncABBuffer(MappedByteBuffer mappedByteBuffer) {
        if (this.sizeChanged && mappedByteBuffer != this.aBuffer) {
            mappedByteBuffer.putInt(0, this.dataEnd - 12);
        }
        mappedByteBuffer.putLong(4, this.checksum);
        int i3 = this.removeStart;
        if (i3 != 0) {
            mappedByteBuffer.put(i3, this.fastBuffer.f123637a[i3]);
        }
        if (this.updateSize != 0) {
            mappedByteBuffer.position(this.updateStart);
            mappedByteBuffer.put(this.fastBuffer.f123637a, this.updateStart, this.updateSize);
        }
    }

    private void toBlockingMode() {
        this.writingMode = 1;
        C16501ar.m113103a(this.aChannel);
        C16501ar.m113103a(this.bChannel);
        this.aChannel = null;
        this.bChannel = null;
        this.aBuffer = null;
        this.bBuffer = null;
    }

    private void truncate(int i3) {
        int i4 = PAGE_SIZE;
        int newCapacity = getNewCapacity(i4, i3 + i4);
        byte[] bArr = this.fastBuffer.f123637a;
        if (newCapacity >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[newCapacity];
        System.arraycopy(bArr, 0, bArr2, 0, this.dataEnd);
        this.fastBuffer.f123637a = bArr2;
        if (this.writingMode == 0) {
            try {
                long j3 = newCapacity;
                this.aChannel.truncate(j3);
                FileChannel fileChannel = this.aChannel;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j3);
                this.aBuffer = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.bChannel.truncate(j3);
                MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j3);
                this.bBuffer = map2;
                map2.order(byteOrder);
            } catch (IOException e3) {
                error(new Exception(MAP_FAILED, e3));
                toBlockingMode();
            }
        }
        info(TRUNCATE_FINISH);
    }

    private void tryBlockingIO(File file, File file2) {
        try {
            if (loadWithBlockingIO(file)) {
                return;
            }
        } catch (IOException e3) {
            warning(e3);
        }
        clearData();
        try {
            if (loadWithBlockingIO(file2)) {
                return;
            }
        } catch (IOException e4) {
            warning(e4);
        }
        clearData();
    }

    private void updateBoolean(byte b3, int i3) {
        long jShiftCheckSum = this.checksum ^ shiftCheckSum(1L, i3);
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.put(i3, b3);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.put(i3, b3);
        } else {
            this.fastBuffer.m113158a(4, jShiftCheckSum);
        }
        this.fastBuffer.f123637a[i3] = b3;
    }

    private void updateBytes(int i3, byte[] bArr) {
        int length = bArr.length;
        this.checksum ^= this.fastBuffer.m113155a(i3, length);
        C16519q c16519q = this.fastBuffer;
        c16519q.f123638b = i3;
        c16519q.m113161a(bArr);
        long jM113155a = this.checksum ^ this.fastBuffer.m113155a(i3, length);
        this.checksum = jM113155a;
        if (this.writingMode != 0) {
            this.fastBuffer.m113158a(4, jM113155a);
            return;
        }
        this.aBuffer.putInt(0, -1);
        this.aBuffer.putLong(4, this.checksum);
        this.aBuffer.position(i3);
        this.aBuffer.put(bArr);
        this.aBuffer.putInt(0, this.dataEnd - 12);
        this.bBuffer.putLong(4, this.checksum);
        this.bBuffer.position(i3);
        this.bBuffer.put(bArr);
    }

    private void updateChange() {
        this.checksum ^= this.fastBuffer.m113155a(this.updateStart, this.updateSize);
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            syncABBuffer(this.aBuffer);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            syncABBuffer(this.bBuffer);
        } else {
            if (this.sizeChanged) {
                this.fastBuffer.m113164b(0, this.dataEnd - 12);
            }
            this.fastBuffer.m113158a(4, this.checksum);
        }
        this.sizeChanged = false;
        this.removeStart = 0;
        this.updateSize = 0;
    }

    private void updateInt32(int i3, long j3, int i4) {
        long jShiftCheckSum = shiftCheckSum(j3, i4) ^ this.checksum;
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.putInt(i4, i3);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putInt(i4, i3);
        } else {
            this.fastBuffer.m113158a(4, jShiftCheckSum);
        }
        this.fastBuffer.m113164b(i4, i3);
    }

    private void updateInt64(long j3, long j4, int i3) {
        long jShiftCheckSum = shiftCheckSum(j4, i3) ^ this.checksum;
        this.checksum = jShiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, jShiftCheckSum);
            this.aBuffer.putLong(i3, j3);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putLong(i3, j3);
        } else {
            this.fastBuffer.m113158a(4, jShiftCheckSum);
        }
        this.fastBuffer.m113158a(i3, j3);
    }

    private void updateObject(String str, Object obj, byte[] bArr, C16509g.j jVar) {
        int iSaveArray = saveArray(str, bArr, jVar.mo113139a());
        if (iSaveArray != 0) {
            String str2 = jVar.f123620b ? (String) jVar.f123622d : null;
            remove(jVar.mo113139a(), jVar.f123621c, jVar.f123614a + jVar.f123623e);
            String str3 = this.tempExternalName;
            boolean z2 = str3 != null;
            jVar.f123621c = this.updateStart;
            jVar.f123614a = iSaveArray;
            jVar.f123620b = z2;
            if (z2) {
                jVar.f123622d = str3;
                jVar.f123623e = 32;
                this.tempExternalName = null;
            } else {
                jVar.f123622d = obj;
                jVar.f123623e = bArr.length;
            }
            updateChange();
            checkGC();
            if (str2 != null) {
                C16501ar.m113104a(new File(this.path + this.name, str2));
            }
        }
    }

    private void updateOffset(int i3, int[] iArr) {
        for (C16509g.b bVar : this.data.values()) {
            int i4 = bVar.f123614a;
            if (i4 > i3) {
                int length = (iArr.length >> 1) - 1;
                int i5 = 0;
                while (i5 <= length) {
                    int i6 = (i5 + length) >>> 1;
                    int i7 = iArr[i6 << 1];
                    if (i7 >= i4) {
                        if (i7 <= i4) {
                            length = i6;
                            break;
                        }
                        length = i6 - 1;
                    } else {
                        i5 = i6 + 1;
                    }
                }
                int i8 = iArr[(length << 1) + 1];
                bVar.f123614a -= i8;
                if (bVar.mo113139a() >= 6) {
                    ((C16509g.j) bVar).f123621c -= i8;
                }
            }
        }
    }

    private void warning(Exception exc) {
        InterfaceC16474b interfaceC16474b = this.logger;
        if (interfaceC16474b != null) {
            interfaceC16474b.mo112861b(this.name, exc);
        }
    }

    private int wrapArray(String str, byte[] bArr, byte b3) {
        wrapHeader(str, b3, bArr.length + 2);
        this.fastBuffer.m113160a((short) bArr.length);
        C16519q c16519q = this.fastBuffer;
        int i3 = c16519q.f123638b;
        c16519q.m113161a(bArr);
        return i3;
    }

    private void wrapHeader(String str, byte b3) {
        wrapHeader(str, b3, TYPE_SIZE[b3]);
    }

    private void wrapHeader(String str, byte b3, int i3) {
        int iM113152a = C16519q.m113152a(str);
        checkKeySize(iM113152a);
        this.updateSize = iM113152a + 2 + i3;
        preparePutBytes();
        this.fastBuffer.m113157a(b3);
        putKey(str, iM113152a);
    }

    private boolean writeToABFile(C16519q c16519q) {
        int length = c16519q.f123637a.length;
        File file = new File(this.path, this.name + A_SUFFIX);
        File file2 = new File(this.path, this.name + B_SUFFIX);
        try {
            if (!C16501ar.m113109c(file) || !C16501ar.m113109c(file2)) {
                throw new Exception(OPEN_FILE_FAILED);
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            long j3 = length;
            randomAccessFile.setLength(j3);
            randomAccessFile2.setLength(j3);
            this.aChannel = randomAccessFile.getChannel();
            this.bChannel = randomAccessFile2.getChannel();
            FileChannel fileChannel = this.aChannel;
            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
            MappedByteBuffer map = fileChannel.map(mapMode, 0L, j3);
            this.aBuffer = map;
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            map.order(byteOrder);
            MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j3);
            this.bBuffer = map2;
            map2.order(byteOrder);
            this.aBuffer.put(c16519q.f123637a, 0, this.dataEnd);
            this.bBuffer.put(c16519q.f123637a, 0, this.dataEnd);
            return true;
        } catch (Exception e3) {
            error(e3);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean writeToCFile() {
        try {
            try {
                File file = new File(this.path, this.name + TEMP_SUFFIX);
                if (C16501ar.m113109c(file)) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.setLength(this.dataEnd);
                    randomAccessFile.write(this.fastBuffer.f123637a, 0, this.dataEnd);
                    randomAccessFile.close();
                    File file2 = new File(this.path, this.name + C_SUFFIX);
                    if (!file2.exists() || file2.delete()) {
                        if (file.renameTo(file2)) {
                            return true;
                        }
                        warning(new Exception("rename failed"));
                    }
                }
            } catch (Exception e3) {
                error(e3);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clear() {
        resetData();
        if (this.writingMode != 0) {
            deleteCFiles();
        }
    }

    public synchronized boolean commit() {
        this.autoCommit = true;
        return commitToCFile();
    }

    public synchronized boolean contains(String str) {
        return this.data.containsKey(str);
    }

    public synchronized void disableAutoCommit() {
        this.autoCommit = false;
    }

    public synchronized void force() {
        if (this.writingMode == 0) {
            this.aBuffer.force();
            this.bBuffer.force();
        }
    }

    /* JADX INFO: renamed from: gc */
    void m112855gc(int i3) {
        Collections.sort(this.invalids);
        mergeInvalids();
        C16475c c16475c = this.invalids.get(0);
        int i4 = c16475c.f123449b;
        int i5 = this.dataEnd;
        int i6 = i5 - this.invalidBytes;
        int i7 = i6 - 12;
        int i8 = i6 - i4;
        int i9 = i5 - i4;
        boolean z2 = i7 < i9 + i8;
        if (!z2) {
            this.checksum ^= this.fastBuffer.m113155a(i4, i9);
        }
        int size = this.invalids.size();
        int i10 = size - 1;
        int i11 = this.dataEnd - this.invalids.get(i10).f123448a;
        int[] iArr = new int[(i11 > 0 ? size : i10) << 1];
        int i12 = c16475c.f123449b;
        int i13 = c16475c.f123448a;
        for (int i14 = 1; i14 < size; i14++) {
            C16475c c16475c2 = this.invalids.get(i14);
            int i15 = c16475c2.f123449b - i13;
            byte[] bArr = this.fastBuffer.f123637a;
            System.arraycopy(bArr, i13, bArr, i12, i15);
            int i16 = (i14 - 1) << 1;
            iArr[i16] = i13;
            iArr[i16 + 1] = i13 - i12;
            i12 += i15;
            i13 = c16475c2.f123448a;
        }
        if (i11 > 0) {
            byte[] bArr2 = this.fastBuffer.f123637a;
            System.arraycopy(bArr2, i13, bArr2, i12, i11);
            int i17 = i10 << 1;
            iArr[i17] = i13;
            iArr[i17 + 1] = i13 - i12;
        }
        clearInvalid();
        if (z2) {
            this.checksum = this.fastBuffer.m113155a(12, i7);
        } else {
            this.checksum ^= this.fastBuffer.m113155a(i4, i8);
        }
        this.dataEnd = i6;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i4);
            this.aBuffer.put(this.fastBuffer.f123637a, i4, i8);
            this.aBuffer.putInt(0, i7);
            this.bBuffer.putInt(0, i7);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i4);
            this.bBuffer.put(this.fastBuffer.f123637a, i4, i8);
        } else {
            this.fastBuffer.m113164b(0, i7);
            this.fastBuffer.m113158a(4, this.checksum);
        }
        updateOffset(i4, iArr);
        int i18 = i6 + i3;
        if (this.fastBuffer.f123637a.length - i18 > TRUNCATE_THRESHOLD) {
            truncate(i18);
        }
        info(GC_FINISH);
    }

    public synchronized Map<String, Object> getAll() {
        Object objValueOf;
        int size = this.data.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, C16509g.b> entry : this.data.entrySet()) {
            String key = entry.getKey();
            C16509g.b value = entry.getValue();
            switch (value.mo113139a()) {
                case 1:
                    objValueOf = Boolean.valueOf(((C16509g.c) value).f123615b);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((C16509g.f) value).f123618b);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((C16509g.e) value).f123617b);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((C16509g.g) value).f123619b);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((C16509g.d) value).f123616b);
                    break;
                case 6:
                    C16509g.i iVar = (C16509g.i) value;
                    objValueOf = iVar.f123620b ? getStringFromFile(iVar) : iVar.f123622d;
                    break;
                case 7:
                    C16509g.a aVar = (C16509g.a) value;
                    objValueOf = aVar.f123620b ? getArrayFromFile(aVar) : aVar.f123622d;
                    break;
                case 8:
                    C16509g.h hVar = (C16509g.h) value;
                    objValueOf = hVar.f123620b ? getObjectFromFile(hVar) : ((C16509g.h) value).f123622d;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
            map.put(key, objValueOf);
        }
        return map;
    }

    public byte[] getArray(String str) {
        return getArray(str, EMPTY_ARRAY);
    }

    public synchronized byte[] getArray(String str, byte[] bArr) {
        try {
            C16509g.a aVar = (C16509g.a) this.data.get(str);
            if (aVar != null) {
                return aVar.f123620b ? getArrayFromFile(aVar) : (byte[]) aVar.f123622d;
            }
            return bArr;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public synchronized boolean getBoolean(String str, boolean z2) {
        C16509g.c cVar = (C16509g.c) this.data.get(str);
        if (cVar != null) {
            z2 = cVar.f123615b;
        }
        return z2;
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public synchronized double getDouble(String str, double d3) {
        C16509g.d dVar = (C16509g.d) this.data.get(str);
        if (dVar != null) {
            d3 = dVar.f123616b;
        }
        return d3;
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public synchronized float getFloat(String str, float f3) {
        C16509g.e eVar = (C16509g.e) this.data.get(str);
        if (eVar != null) {
            f3 = eVar.f123617b;
        }
        return f3;
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public synchronized int getInt(String str, int i3) {
        C16509g.f fVar = (C16509g.f) this.data.get(str);
        if (fVar != null) {
            i3 = fVar.f123618b;
        }
        return i3;
    }

    public synchronized long getLong(String str) {
        C16509g.g gVar;
        gVar = (C16509g.g) this.data.get(str);
        return gVar == null ? 0L : gVar.f123619b;
    }

    public synchronized long getLong(String str, long j3) {
        C16509g.g gVar = (C16509g.g) this.data.get(str);
        if (gVar != null) {
            j3 = gVar.f123619b;
        }
        return j3;
    }

    public synchronized <T> T getObject(String str) {
        try {
            C16509g.h hVar = (C16509g.h) this.data.get(str);
            if (hVar != null) {
                return hVar.f123620b ? (T) getObjectFromFile(hVar) : (T) hVar.f123622d;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public synchronized String getString(String str, String str2) {
        try {
            C16509g.i iVar = (C16509g.i) this.data.get(str);
            if (iVar != null) {
                return iVar.f123620b ? getStringFromFile(iVar) : (String) iVar.f123622d;
            }
            return str2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Set<String> getStringSet(String str) {
        return (Set) getObject(str);
    }

    public void putAll(Map<String, Object> map) {
        putAll(map, null);
    }

    public synchronized void putAll(Map<String, Object> map, Map<Class, InterfaceC16473a> map2) {
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        putDouble(key, ((Double) value).doubleValue());
                    } else if (value instanceof Set) {
                        Set set = (Set) value;
                        if (!set.isEmpty() && (set.iterator().next() instanceof String)) {
                            putStringSet(key, (Set) value);
                        }
                    } else if (value instanceof byte[]) {
                        putArray(key, (byte[]) value);
                    } else if (map2 != null) {
                        InterfaceC16473a interfaceC16473a = map2.get(value.getClass());
                        if (interfaceC16473a != null) {
                            putObject(key, value, interfaceC16473a);
                        } else {
                            warning(new Exception("missing encoder for type:" + value.getClass()));
                        }
                    } else {
                        warning(new Exception("missing encoders"));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putArray(String str, byte[] bArr) {
        try {
            checkKey(str);
            if (bArr == null) {
                remove(str);
            } else {
                addOrUpdate(str, bArr, bArr, (C16509g.a) this.data.get(str), (byte) 7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putBoolean(String str, boolean z2) {
        try {
            checkKey(str);
            C16509g.c cVar = (C16509g.c) this.data.get(str);
            if (cVar == null) {
                wrapHeader(str, (byte) 1);
                C16519q c16519q = this.fastBuffer;
                int i3 = c16519q.f123638b;
                c16519q.m113157a(z2 ? (byte) 1 : (byte) 0);
                updateChange();
                this.data.put(str, new C16509g.c(i3, z2));
                checkIfCommit();
            } else if (cVar.f123615b != z2) {
                cVar.f123615b = z2;
                updateBoolean(z2 ? (byte) 1 : (byte) 0, cVar.f123614a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putDouble(String str, double d3) {
        try {
            checkKey(str);
            C16509g.d dVar = (C16509g.d) this.data.get(str);
            if (dVar == null) {
                wrapHeader(str, (byte) 5);
                C16519q c16519q = this.fastBuffer;
                int i3 = c16519q.f123638b;
                c16519q.m113159a(Double.doubleToRawLongBits(d3));
                updateChange();
                this.data.put(str, new C16509g.d(i3, d3));
                checkIfCommit();
            } else if (dVar.f123616b != d3) {
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(d3);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(dVar.f123616b) ^ jDoubleToRawLongBits;
                dVar.f123616b = d3;
                updateInt64(jDoubleToRawLongBits, jDoubleToRawLongBits2, dVar.f123614a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putFloat(String str, float f3) {
        try {
            checkKey(str);
            C16509g.e eVar = (C16509g.e) this.data.get(str);
            if (eVar == null) {
                wrapHeader(str, (byte) 3);
                C16519q c16519q = this.fastBuffer;
                int i3 = c16519q.f123638b;
                c16519q.m113163b(Float.floatToRawIntBits(f3));
                updateChange();
                this.data.put(str, new C16509g.e(i3, f3));
                checkIfCommit();
            } else if (eVar.f123617b != f3) {
                int iFloatToRawIntBits = Float.floatToRawIntBits(f3);
                long jFloatToRawIntBits = ((long) (Float.floatToRawIntBits(eVar.f123617b) ^ iFloatToRawIntBits)) & 4294967295L;
                eVar.f123617b = f3;
                updateInt32(iFloatToRawIntBits, jFloatToRawIntBits, eVar.f123614a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putInt(String str, int i3) {
        try {
            checkKey(str);
            C16509g.f fVar = (C16509g.f) this.data.get(str);
            if (fVar == null) {
                wrapHeader(str, (byte) 2);
                C16519q c16519q = this.fastBuffer;
                int i4 = c16519q.f123638b;
                c16519q.m113163b(i3);
                updateChange();
                this.data.put(str, new C16509g.f(i4, i3));
                checkIfCommit();
            } else {
                int i5 = fVar.f123618b;
                if (i5 != i3) {
                    fVar.f123618b = i3;
                    updateInt32(i3, ((long) (i5 ^ i3)) & 4294967295L, fVar.f123614a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putLong(String str, long j3) {
        try {
            checkKey(str);
            C16509g.g gVar = (C16509g.g) this.data.get(str);
            if (gVar == null) {
                wrapHeader(str, (byte) 4);
                C16519q c16519q = this.fastBuffer;
                int i3 = c16519q.f123638b;
                c16519q.m113159a(j3);
                updateChange();
                this.data.put(str, new C16509g.g(i3, j3));
                checkIfCommit();
            } else {
                long j4 = gVar.f123619b;
                if (j4 != j3) {
                    gVar.f123619b = j3;
                    updateInt64(j3, j3 ^ j4, gVar.f123614a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized <T> void putObject(String str, T t2, InterfaceC16473a<T> interfaceC16473a) {
        byte[] bArrMo112858a;
        checkKey(str);
        if (interfaceC16473a == null) {
            throw new IllegalArgumentException("Encoder is null");
        }
        String strMo112857a = interfaceC16473a.mo112857a();
        if (strMo112857a == null || strMo112857a.isEmpty() || strMo112857a.length() > 50) {
            throw new IllegalArgumentException("Invalid encoder tag:" + strMo112857a);
        }
        if (!this.encoderMap.containsKey(strMo112857a)) {
            throw new IllegalArgumentException("Encoder hasn't been registered");
        }
        if (t2 == null) {
            remove(str);
            return;
        }
        try {
            bArrMo112858a = interfaceC16473a.mo112858a(t2);
        } catch (Exception e3) {
            error(e3);
            bArrMo112858a = null;
        }
        if (bArrMo112858a == null) {
            remove(str);
            return;
        }
        int iM113152a = C16519q.m113152a(strMo112857a);
        C16519q c16519q = new C16519q(iM113152a + 1 + bArrMo112858a.length);
        c16519q.m113157a((byte) iM113152a);
        c16519q.m113165b(strMo112857a);
        c16519q.m113161a(bArrMo112858a);
        addOrUpdate(str, t2, c16519q.f123637a, (C16509g.h) this.data.get(str), (byte) 8);
    }

    public synchronized void putString(String str, String str2) {
        try {
            checkKey(str);
            if (str2 == null) {
                remove(str);
            } else {
                C16509g.i iVar = (C16509g.i) this.data.get(str);
                if (str2.length() * 3 < 2048) {
                    fastPutString(str, str2, iVar);
                } else {
                    addOrUpdate(str, str2, str2.isEmpty() ? EMPTY_ARRAY : str2.getBytes(StandardCharsets.UTF_8), iVar, (byte) 6);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putStringSet(String str, Set<String> set) {
        try {
            if (set == null) {
                remove(str);
            } else {
                putObject(str, set, C16498ao.f123568a);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void remove(String str) {
        try {
            C16509g.b bVar = this.data.get(str);
            if (bVar != null) {
                this.data.remove(str);
                byte bMo113139a = bVar.mo113139a();
                String str2 = null;
                if (bMo113139a <= 5) {
                    int iM113152a = C16519q.m113152a(str);
                    int i3 = bVar.f123614a;
                    remove(bMo113139a, i3 - (iM113152a + 2), i3 + TYPE_SIZE[bMo113139a]);
                } else {
                    C16509g.j jVar = (C16509g.j) bVar;
                    remove(bMo113139a, jVar.f123621c, jVar.f123614a + jVar.f123623e);
                    if (jVar.f123620b) {
                        str2 = (String) jVar.f123622d;
                    }
                }
                byte b3 = (byte) (bMo113139a | (-128));
                if (this.writingMode == 0) {
                    this.aBuffer.putLong(4, this.checksum);
                    this.aBuffer.put(this.removeStart, b3);
                    this.bBuffer.putLong(4, this.checksum);
                    this.bBuffer.put(this.removeStart, b3);
                } else {
                    this.fastBuffer.m113158a(4, this.checksum);
                }
                this.removeStart = 0;
                if (str2 != null) {
                    C16501ar.m113104a(new File(this.path + this.name, str2));
                }
                checkGC();
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String toString() {
        return "FastKV: path:" + this.path + " name:" + this.name;
    }
}
