package org.threeten.p424bp.zone;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StreamCorruptedException;
import java.net.URL;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.threeten.p424bp.jdk8.Jdk8Methods;

/* JADX INFO: loaded from: classes7.dex */
public final class TzdbZoneRulesProvider extends ZoneRulesProvider {
    private List<String> regionIds;
    private final ConcurrentNavigableMap<String, Version> versions = new ConcurrentSkipListMap();
    private Set<String> loadedUrls = new CopyOnWriteArraySet();

    /* JADX INFO: loaded from: classes2.dex */
    static class Version {
        private final String[] regionArray;
        private final AtomicReferenceArray<Object> ruleData;
        private final short[] ruleIndices;
        private final String versionId;

        Version(String str, String[] strArr, short[] sArr, AtomicReferenceArray<Object> atomicReferenceArray) {
            this.ruleData = atomicReferenceArray;
            this.versionId = str;
            this.regionArray = strArr;
            this.ruleIndices = sArr;
        }

        ZoneRules createRule(short s2) throws Exception {
            Object obj = this.ruleData.get(s2);
            if (obj instanceof byte[]) {
                obj = Ser.read(new DataInputStream(new ByteArrayInputStream((byte[]) obj)));
                this.ruleData.set(s2, obj);
            }
            return (ZoneRules) obj;
        }

        ZoneRules getRules(String str) {
            int iBinarySearch = Arrays.binarySearch(this.regionArray, str);
            if (iBinarySearch < 0) {
                return null;
            }
            try {
                return createRule(this.ruleIndices[iBinarySearch]);
            } catch (Exception e3) {
                throw new ZoneRulesException("Invalid binary time-zone data: TZDB:" + str + ", version: " + this.versionId, e3);
            }
        }

        public String toString() {
            return this.versionId;
        }
    }

    public TzdbZoneRulesProvider() {
        if (!load(ZoneRulesProvider.class.getClassLoader())) {
            throw new ZoneRulesException("No time-zone rules found for 'TZDB'");
        }
    }

    public TzdbZoneRulesProvider(InputStream inputStream) {
        try {
            load(inputStream);
        } catch (Exception e3) {
            throw new ZoneRulesException("Unable to load TZDB time-zone rules", e3);
        }
    }

    public TzdbZoneRulesProvider(URL url) {
        try {
            if (load(url)) {
                return;
            }
            throw new ZoneRulesException("No time-zone rules found: " + url);
        } catch (Exception e3) {
            throw new ZoneRulesException("Unable to load TZDB time-zone rules: " + url, e3);
        }
    }

    private boolean load(InputStream inputStream) throws IOException {
        boolean z2 = false;
        for (Version version : loadData(inputStream)) {
            Version versionPutIfAbsent = this.versions.putIfAbsent(version.versionId, version);
            if (versionPutIfAbsent != null && !versionPutIfAbsent.versionId.equals(version.versionId)) {
                throw new ZoneRulesException("Data already loaded for TZDB time-zone rules version: " + version.versionId);
            }
            z2 = true;
        }
        return z2;
    }

    private boolean load(ClassLoader classLoader) {
        URL url = null;
        try {
            Enumeration<URL> resources = classLoader.getResources("org/threeten/bp/TZDB.dat");
            boolean zLoad = false;
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                try {
                    zLoad |= load(urlNextElement);
                    url = urlNextElement;
                } catch (Exception e3) {
                    e = e3;
                    url = urlNextElement;
                    throw new ZoneRulesException("Unable to load TZDB time-zone rules: " + url, e);
                }
            }
            return zLoad;
        } catch (Exception e4) {
            e = e4;
        }
    }

    private boolean load(URL url) throws Throwable {
        InputStream inputStreamOpenStream;
        if (!this.loadedUrls.add(url.toExternalForm())) {
            return false;
        }
        try {
            inputStreamOpenStream = FirebasePerfUrlConnection.openStream(url);
            try {
                boolean zLoad = load(inputStreamOpenStream);
                if (inputStreamOpenStream == null) {
                    return zLoad;
                }
                inputStreamOpenStream.close();
                return zLoad;
            } catch (Throwable th) {
                th = th;
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenStream = null;
        }
    }

    private Iterable<Version> loadData(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        if (dataInputStream.readByte() != 1) {
            throw new StreamCorruptedException("File format not recognised");
        }
        if (!"TZDB".equals(dataInputStream.readUTF())) {
            throw new StreamCorruptedException("File format not recognised");
        }
        int i3 = dataInputStream.readShort();
        String[] strArr = new String[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            strArr[i4] = dataInputStream.readUTF();
        }
        int i5 = dataInputStream.readShort();
        String[] strArr2 = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            strArr2[i6] = dataInputStream.readUTF();
        }
        this.regionIds = Arrays.asList(strArr2);
        int i7 = dataInputStream.readShort();
        Object[] objArr = new Object[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            byte[] bArr = new byte[dataInputStream.readShort()];
            dataInputStream.readFully(bArr);
            objArr[i8] = bArr;
        }
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(objArr);
        HashSet hashSet = new HashSet(i3);
        for (int i9 = 0; i9 < i3; i9++) {
            int i10 = dataInputStream.readShort();
            String[] strArr3 = new String[i10];
            short[] sArr = new short[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                strArr3[i11] = strArr2[dataInputStream.readShort()];
                sArr[i11] = dataInputStream.readShort();
            }
            hashSet.add(new Version(strArr[i9], strArr3, sArr, atomicReferenceArray));
        }
        return hashSet;
    }

    @Override // org.threeten.p424bp.zone.ZoneRulesProvider
    protected ZoneRules provideRules(String str, boolean z2) {
        Jdk8Methods.requireNonNull(str, "zoneId");
        ZoneRules rules = this.versions.lastEntry().getValue().getRules(str);
        if (rules != null) {
            return rules;
        }
        throw new ZoneRulesException("Unknown time-zone ID: " + str);
    }

    @Override // org.threeten.p424bp.zone.ZoneRulesProvider
    protected NavigableMap<String, ZoneRules> provideVersions(String str) {
        TreeMap treeMap = new TreeMap();
        for (Version version : this.versions.values()) {
            ZoneRules rules = version.getRules(str);
            if (rules != null) {
                treeMap.put(version.versionId, rules);
            }
        }
        return treeMap;
    }

    @Override // org.threeten.p424bp.zone.ZoneRulesProvider
    protected Set<String> provideZoneIds() {
        return new HashSet(this.regionIds);
    }

    public String toString() {
        return "TZDB";
    }
}
