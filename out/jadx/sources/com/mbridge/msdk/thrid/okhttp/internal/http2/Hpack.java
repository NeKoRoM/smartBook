package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.json.C13293am;
import com.json.C14330zk;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.thrid.okhttp.internal.Util;
import com.mbridge.msdk.thrid.okio.Buffer;
import com.mbridge.msdk.thrid.okio.BufferedSource;
import com.mbridge.msdk.thrid.okio.ByteString;
import com.mbridge.msdk.thrid.okio.Okio;
import com.mbridge.msdk.thrid.okio.Source;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
final class Hpack {
    static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX;
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_5_BITS = 31;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    static final Header[] STATIC_HEADER_TABLE;

    /* JADX INFO: loaded from: classes13.dex */
    static final class Reader {
        Header[] dynamicTable;
        int dynamicTableByteCount;
        int headerCount;
        private final List<Header> headerList;
        private final int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        int nextHeaderIndex;
        private final BufferedSource source;

        Reader(int i3, int i4, Source source) {
            this.headerList = new ArrayList();
            Header[] headerArr = new Header[8];
            this.dynamicTable = headerArr;
            this.nextHeaderIndex = headerArr.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
            this.headerTableSizeSetting = i3;
            this.maxDynamicTableByteCount = i4;
            this.source = Okio.buffer(source);
        }

        Reader(int i3, Source source) {
            this(i3, i3, source);
        }

        private void adjustDynamicTableByteCount() {
            int i3 = this.maxDynamicTableByteCount;
            int i4 = this.dynamicTableByteCount;
            if (i3 < i4) {
                if (i3 == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(i4 - i3);
                }
            }
        }

        private void clearDynamicTable() {
            Arrays.fill(this.dynamicTable, (Object) null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private int dynamicTableIndex(int i3) {
            return this.nextHeaderIndex + 1 + i3;
        }

        private int evictToRecoverBytes(int i3) {
            int i4;
            int i5 = 0;
            if (i3 > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i4 = this.nextHeaderIndex;
                    if (length < i4 || i3 <= 0) {
                        break;
                    }
                    int i6 = this.dynamicTable[length].hpackSize;
                    i3 -= i6;
                    this.dynamicTableByteCount -= i6;
                    this.headerCount--;
                    i5++;
                }
                Header[] headerArr = this.dynamicTable;
                System.arraycopy(headerArr, i4 + 1, headerArr, i4 + 1 + i5, this.headerCount);
                this.nextHeaderIndex += i5;
            }
            return i5;
        }

        private ByteString getName(int i3) throws IOException {
            if (isStaticHeader(i3)) {
                return Hpack.STATIC_HEADER_TABLE[i3].name;
            }
            int iDynamicTableIndex = dynamicTableIndex(i3 - Hpack.STATIC_HEADER_TABLE.length);
            if (iDynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (iDynamicTableIndex < headerArr.length) {
                    return headerArr[iDynamicTableIndex].name;
                }
            }
            throw new IOException("Header index too large " + (i3 + 1));
        }

        private void insertIntoDynamicTable(int i3, Header header) {
            this.headerList.add(header);
            int i4 = header.hpackSize;
            if (i3 != -1) {
                i4 -= this.dynamicTable[dynamicTableIndex(i3)].hpackSize;
            }
            int i5 = this.maxDynamicTableByteCount;
            if (i4 > i5) {
                clearDynamicTable();
                return;
            }
            int iEvictToRecoverBytes = evictToRecoverBytes((this.dynamicTableByteCount + i4) - i5);
            if (i3 == -1) {
                int i6 = this.headerCount + 1;
                Header[] headerArr = this.dynamicTable;
                if (i6 > headerArr.length) {
                    Header[] headerArr2 = new Header[headerArr.length * 2];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = headerArr2;
                }
                int i7 = this.nextHeaderIndex;
                this.nextHeaderIndex = i7 - 1;
                this.dynamicTable[i7] = header;
                this.headerCount++;
            } else {
                this.dynamicTable[i3 + dynamicTableIndex(i3) + iEvictToRecoverBytes] = header;
            }
            this.dynamicTableByteCount += i4;
        }

        private boolean isStaticHeader(int i3) {
            return i3 >= 0 && i3 <= Hpack.STATIC_HEADER_TABLE.length - 1;
        }

        private int readByte() throws IOException {
            return this.source.readByte() & 255;
        }

        private void readIndexedHeader(int i3) throws IOException {
            if (isStaticHeader(i3)) {
                this.headerList.add(Hpack.STATIC_HEADER_TABLE[i3]);
                return;
            }
            int iDynamicTableIndex = dynamicTableIndex(i3 - Hpack.STATIC_HEADER_TABLE.length);
            if (iDynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (iDynamicTableIndex < headerArr.length) {
                    this.headerList.add(headerArr[iDynamicTableIndex]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i3 + 1));
        }

        private void readLiteralHeaderWithIncrementalIndexingIndexedName(int i3) throws IOException {
            insertIntoDynamicTable(-1, new Header(getName(i3), readByteString()));
        }

        private void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            insertIntoDynamicTable(-1, new Header(Hpack.checkLowercase(readByteString()), readByteString()));
        }

        private void readLiteralHeaderWithoutIndexingIndexedName(int i3) throws IOException {
            this.headerList.add(new Header(getName(i3), readByteString()));
        }

        private void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            this.headerList.add(new Header(Hpack.checkLowercase(readByteString()), readByteString()));
        }

        public List<Header> getAndResetHeaderList() {
            ArrayList arrayList = new ArrayList(this.headerList);
            this.headerList.clear();
            return arrayList;
        }

        int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }

        ByteString readByteString() throws IOException {
            int i3 = readByte();
            boolean z2 = (i3 & 128) == 128;
            int i4 = readInt(i3, 127);
            return z2 ? ByteString.m114550of(Huffman.get().decode(this.source.readByteArray(i4))) : this.source.readByteString(i4);
        }

        void readHeaders() throws IOException {
            while (!this.source.exhausted()) {
                byte b3 = this.source.readByte();
                int i3 = b3 & 255;
                if (i3 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b3 & 128) == 128) {
                    readIndexedHeader(readInt(i3, 127) - 1);
                } else if (i3 == 64) {
                    readLiteralHeaderWithIncrementalIndexingNewName();
                } else if ((b3 & 64) == 64) {
                    readLiteralHeaderWithIncrementalIndexingIndexedName(readInt(i3, Hpack.PREFIX_6_BITS) - 1);
                } else if ((b3 & 32) == 32) {
                    int i4 = readInt(i3, 31);
                    this.maxDynamicTableByteCount = i4;
                    if (i4 < 0 || i4 > this.headerTableSizeSetting) {
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                    }
                    adjustDynamicTableByteCount();
                } else if (i3 == 16 || i3 == 0) {
                    readLiteralHeaderWithoutIndexingNewName();
                } else {
                    readLiteralHeaderWithoutIndexingIndexedName(readInt(i3, 15) - 1);
                }
            }
        }

        int readInt(int i3, int i4) throws IOException {
            int i5 = i3 & i4;
            if (i5 < i4) {
                return i5;
            }
            int i6 = 0;
            while (true) {
                int i7 = readByte();
                if ((i7 & 128) == 0) {
                    return i4 + (i7 << i6);
                }
                i4 += (i7 & 127) << i6;
                i6 += 7;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class Writer {
        private static final int SETTINGS_HEADER_TABLE_SIZE = 4096;
        private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16384;
        Header[] dynamicTable;
        int dynamicTableByteCount;
        private boolean emitDynamicTableSizeUpdate;
        int headerCount;
        int headerTableSizeSetting;
        int maxDynamicTableByteCount;
        int nextHeaderIndex;
        private final Buffer out;
        private int smallestHeaderTableSizeSetting;
        private final boolean useCompression;

        Writer(int i3, boolean z2, Buffer buffer) {
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            Header[] headerArr = new Header[8];
            this.dynamicTable = headerArr;
            this.nextHeaderIndex = headerArr.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
            this.headerTableSizeSetting = i3;
            this.maxDynamicTableByteCount = i3;
            this.useCompression = z2;
            this.out = buffer;
        }

        Writer(Buffer buffer) {
            this(4096, true, buffer);
        }

        private void adjustDynamicTableByteCount() {
            int i3 = this.maxDynamicTableByteCount;
            int i4 = this.dynamicTableByteCount;
            if (i3 < i4) {
                if (i3 == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(i4 - i3);
                }
            }
        }

        private void clearDynamicTable() {
            Arrays.fill(this.dynamicTable, (Object) null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private int evictToRecoverBytes(int i3) {
            int i4;
            int i5 = 0;
            if (i3 > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i4 = this.nextHeaderIndex;
                    if (length < i4 || i3 <= 0) {
                        break;
                    }
                    int i6 = this.dynamicTable[length].hpackSize;
                    i3 -= i6;
                    this.dynamicTableByteCount -= i6;
                    this.headerCount--;
                    i5++;
                }
                Header[] headerArr = this.dynamicTable;
                System.arraycopy(headerArr, i4 + 1, headerArr, i4 + 1 + i5, this.headerCount);
                Header[] headerArr2 = this.dynamicTable;
                int i7 = this.nextHeaderIndex;
                Arrays.fill(headerArr2, i7 + 1, i7 + 1 + i5, (Object) null);
                this.nextHeaderIndex += i5;
            }
            return i5;
        }

        private void insertIntoDynamicTable(Header header) {
            int i3 = header.hpackSize;
            int i4 = this.maxDynamicTableByteCount;
            if (i3 > i4) {
                clearDynamicTable();
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i3) - i4);
            int i5 = this.headerCount + 1;
            Header[] headerArr = this.dynamicTable;
            if (i5 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = headerArr2;
            }
            int i6 = this.nextHeaderIndex;
            this.nextHeaderIndex = i6 - 1;
            this.dynamicTable[i6] = header;
            this.headerCount++;
            this.dynamicTableByteCount += i3;
        }

        void setHeaderTableSizeSetting(int i3) {
            this.headerTableSizeSetting = i3;
            int iMin = Math.min(i3, 16384);
            int i4 = this.maxDynamicTableByteCount;
            if (i4 == iMin) {
                return;
            }
            if (iMin < i4) {
                this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, iMin);
            }
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = iMin;
            adjustDynamicTableByteCount();
        }

        void writeByteString(ByteString byteString) throws IOException {
            if (!this.useCompression || Huffman.get().encodedLength(byteString) >= byteString.size()) {
                writeInt(byteString.size(), 127, 0);
                this.out.write(byteString);
                return;
            }
            Buffer buffer = new Buffer();
            Huffman.get().encode(byteString, buffer);
            ByteString byteString2 = buffer.readByteString();
            writeInt(byteString2.size(), 127, 128);
            this.out.write(byteString2);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x0078  */
        /* JADX WARN: Code duplicated, block: B:30:0x0084  */
        /* JADX WARN: Code duplicated, block: B:33:0x0099 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x009b  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:55:0x0090 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00a3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00a3 A[SYNTHETIC] */
        void writeHeaders(List<Header> list) throws IOException {
            int length;
            int length2;
            int i3;
            int length3;
            if (this.emitDynamicTableSizeUpdate) {
                int i4 = this.smallestHeaderTableSizeSetting;
                if (i4 < this.maxDynamicTableByteCount) {
                    writeInt(i4, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                writeInt(this.maxDynamicTableByteCount, 31, 32);
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                Header header = list.get(i5);
                ByteString asciiLowercase = header.name.toAsciiLowercase();
                ByteString byteString = header.value;
                Integer num = Hpack.NAME_TO_FIRST_INDEX.get(asciiLowercase);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 > 1 && length2 < 8) {
                        Header[] headerArr = Hpack.STATIC_HEADER_TABLE;
                        if (Util.equal(headerArr[iIntValue].value, byteString)) {
                            length = length2;
                        } else if (Util.equal(headerArr[length2].value, byteString)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                        if (length2 == -1) {
                            length3 = this.dynamicTable.length;
                            for (i3 = this.nextHeaderIndex + 1; i3 < length3; i3++) {
                                if (!Util.equal(this.dynamicTable[i3].name, asciiLowercase)) {
                                    if (Util.equal(this.dynamicTable[i3].value, byteString)) {
                                        length2 = (i3 - this.nextHeaderIndex) + Hpack.STATIC_HEADER_TABLE.length;
                                        break;
                                    } else if (length == -1) {
                                        length = (i3 - this.nextHeaderIndex) + Hpack.STATIC_HEADER_TABLE.length;
                                    }
                                }
                            }
                        }
                        if (length2 != -1) {
                            writeInt(length2, 127, 128);
                        } else if (length == -1) {
                            this.out.writeByte(64);
                            writeByteString(asciiLowercase);
                            writeByteString(byteString);
                            insertIntoDynamicTable(header);
                        } else if (asciiLowercase.startsWith(Header.PSEUDO_PREFIX) || Header.TARGET_AUTHORITY.equals(asciiLowercase)) {
                            writeInt(length, Hpack.PREFIX_6_BITS, 64);
                            writeByteString(byteString);
                            insertIntoDynamicTable(header);
                        } else {
                            writeInt(length, 15, 0);
                            writeByteString(byteString);
                        }
                    }
                    length = length2;
                } else {
                    length = -1;
                }
                length2 = -1;
                if (length2 == -1) {
                    length3 = this.dynamicTable.length;
                    while (i3 < length3) {
                        if (!Util.equal(this.dynamicTable[i3].name, asciiLowercase)) {
                            if (Util.equal(this.dynamicTable[i3].value, byteString)) {
                                length2 = (i3 - this.nextHeaderIndex) + Hpack.STATIC_HEADER_TABLE.length;
                                break;
                            } else if (length == -1) {
                                length = (i3 - this.nextHeaderIndex) + Hpack.STATIC_HEADER_TABLE.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    writeInt(length2, 127, 128);
                } else if (length == -1) {
                    this.out.writeByte(64);
                    writeByteString(asciiLowercase);
                    writeByteString(byteString);
                    insertIntoDynamicTable(header);
                } else if (asciiLowercase.startsWith(Header.PSEUDO_PREFIX)) {
                    writeInt(length, Hpack.PREFIX_6_BITS, 64);
                    writeByteString(byteString);
                    insertIntoDynamicTable(header);
                } else {
                    writeInt(length, Hpack.PREFIX_6_BITS, 64);
                    writeByteString(byteString);
                    insertIntoDynamicTable(header);
                }
            }
        }

        void writeInt(int i3, int i4, int i5) {
            if (i3 < i4) {
                this.out.writeByte(i3 | i5);
                return;
            }
            this.out.writeByte(i5 | i4);
            int i6 = i3 - i4;
            while (i6 >= 128) {
                this.out.writeByte(128 | (i6 & 127));
                i6 >>>= 7;
            }
            this.out.writeByte(i6);
        }
    }

    static {
        Header header = new Header(Header.TARGET_AUTHORITY, "");
        ByteString byteString = Header.TARGET_METHOD;
        Header header2 = new Header(byteString, C13293am.f99294a);
        Header header3 = new Header(byteString, C13293am.f99295b);
        ByteString byteString2 = Header.TARGET_PATH;
        Header header4 = new Header(byteString2, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        Header header5 = new Header(byteString2, "/index.html");
        ByteString byteString3 = Header.TARGET_SCHEME;
        Header header6 = new Header(byteString3, "http");
        Header header7 = new Header(byteString3, HttpRequest.DEFAULT_SCHEME);
        ByteString byteString4 = Header.RESPONSE_STATUS;
        STATIC_HEADER_TABLE = new Header[]{header, header2, header3, header4, header5, header6, header7, new Header(byteString4, "200"), new Header(byteString4, "204"), new Header(byteString4, "206"), new Header(byteString4, "304"), new Header(byteString4, "400"), new Header(byteString4, "404"), new Header(byteString4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header(IronSourceSegment.AGE, ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header(DownloadModel.ETAG, ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header(ToolBar.REFRESH, ""), new Header("retry-after", ""), new Header(C14330zk.f104882a, ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        NAME_TO_FIRST_INDEX = nameToFirstIndex();
    }

    private Hpack() {
    }

    static ByteString checkLowercase(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i3 = 0; i3 < size; i3++) {
            byte b3 = byteString.getByte(i3);
            if (b3 >= 65 && b3 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    private static Map<ByteString, Integer> nameToFirstIndex() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(STATIC_HEADER_TABLE.length);
        int i3 = 0;
        while (true) {
            Header[] headerArr = STATIC_HEADER_TABLE;
            if (i3 >= headerArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(headerArr[i3].name)) {
                linkedHashMap.put(headerArr[i3].name, Integer.valueOf(i3));
            }
            i3++;
        }
    }
}
