package com.google.i18n.phonenumbers;

import androidx.compose.animation.core.AbstractC0565k;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
final class MetadataManager {

    /* JADX INFO: renamed from: a */
    static final MetadataLoader f92991a = new MetadataLoader() { // from class: com.google.i18n.phonenumbers.MetadataManager.1
        @Override // com.google.i18n.phonenumbers.MetadataLoader
        /* JADX INFO: renamed from: a */
        public InputStream mo87478a(String str) {
            return MetadataManager.class.getResourceAsStream(str);
        }
    };

    /* JADX INFO: renamed from: b */
    private static final Logger f92992b = Logger.getLogger(MetadataManager.class.getName());

    /* JADX INFO: renamed from: c */
    private static final ConcurrentHashMap f92993c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    private static final ConcurrentHashMap f92994d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private static final Set f92995e = AlternateFormatsCountryCodeSet.m87476a();

    /* JADX INFO: renamed from: f */
    private static final Set f92996f = ShortNumbersRegionCodeSet.m87684a();

    /* JADX INFO: loaded from: classes14.dex */
    static class SingleFileMetadataMaps {

        /* JADX INFO: renamed from: a */
        private final Map f92997a;

        /* JADX INFO: renamed from: b */
        private final Map f92998b;

        private SingleFileMetadataMaps(Map map, Map map2) {
            this.f92997a = Collections.unmodifiableMap(map);
            this.f92998b = Collections.unmodifiableMap(map2);
        }

        /* JADX INFO: renamed from: c */
        static SingleFileMetadataMaps m87485c(String str, MetadataLoader metadataLoader) {
            List<Phonemetadata.PhoneMetadata> listM87482d = MetadataManager.m87482d(str, metadataLoader);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (Phonemetadata.PhoneMetadata phoneMetadata : listM87482d) {
                String strM87618d = phoneMetadata.m87618d();
                if ("001".equals(strM87618d)) {
                    map2.put(Integer.valueOf(phoneMetadata.m87612a()), phoneMetadata);
                } else {
                    map.put(strM87618d, phoneMetadata);
                }
            }
            return new SingleFileMetadataMaps(map, map2);
        }

        /* JADX INFO: renamed from: a */
        Phonemetadata.PhoneMetadata m87486a(int i3) {
            return (Phonemetadata.PhoneMetadata) this.f92998b.get(Integer.valueOf(i3));
        }

        /* JADX INFO: renamed from: b */
        Phonemetadata.PhoneMetadata m87487b(String str) {
            return (Phonemetadata.PhoneMetadata) this.f92997a.get(str);
        }
    }

    /* JADX INFO: renamed from: b */
    static Phonemetadata.PhoneMetadata m87480b(int i3) {
        if (f92995e.contains(Integer.valueOf(i3))) {
            return m87481c(Integer.valueOf(i3), f92993c, "/com/google/i18n/phonenumbers/data/PhoneNumberAlternateFormatsProto", f92991a);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    static Phonemetadata.PhoneMetadata m87481c(Object obj, ConcurrentHashMap concurrentHashMap, String str, MetadataLoader metadataLoader) {
        Phonemetadata.PhoneMetadata phoneMetadata = (Phonemetadata.PhoneMetadata) concurrentHashMap.get(obj);
        if (phoneMetadata != null) {
            return phoneMetadata;
        }
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + strValueOf.length());
        sb.append(str);
        sb.append("_");
        sb.append(strValueOf);
        String string = sb.toString();
        List listM87482d = m87482d(string, metadataLoader);
        if (listM87482d.size() > 1) {
            Logger logger = f92992b;
            Level level = Level.WARNING;
            String strValueOf2 = String.valueOf(string);
            logger.log(level, strValueOf2.length() != 0 ? "more than one metadata in file ".concat(strValueOf2) : new String("more than one metadata in file "));
        }
        Phonemetadata.PhoneMetadata phoneMetadata2 = (Phonemetadata.PhoneMetadata) listM87482d.get(0);
        Phonemetadata.PhoneMetadata phoneMetadata3 = (Phonemetadata.PhoneMetadata) concurrentHashMap.putIfAbsent(obj, phoneMetadata2);
        return phoneMetadata3 != null ? phoneMetadata3 : phoneMetadata2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static List m87482d(String str, MetadataLoader metadataLoader) {
        InputStream inputStreamMo87478a = metadataLoader.mo87478a(str);
        if (inputStreamMo87478a == null) {
            String strValueOf = String.valueOf(str);
            throw new IllegalStateException(strValueOf.length() != 0 ? "missing metadata: ".concat(strValueOf) : new String("missing metadata: "));
        }
        List listM87649b = m87484f(inputStreamMo87478a).m87649b();
        if (listM87649b.size() != 0) {
            return listM87649b;
        }
        String strValueOf2 = String.valueOf(str);
        throw new IllegalStateException(strValueOf2.length() != 0 ? "empty metadata: ".concat(strValueOf2) : new String("empty metadata: "));
    }

    /* JADX INFO: renamed from: e */
    static SingleFileMetadataMaps m87483e(AtomicReference atomicReference, String str, MetadataLoader metadataLoader) {
        SingleFileMetadataMaps singleFileMetadataMaps = (SingleFileMetadataMaps) atomicReference.get();
        if (singleFileMetadataMaps != null) {
            return singleFileMetadataMaps;
        }
        AbstractC0565k.m3758a(atomicReference, null, SingleFileMetadataMaps.m87485c(str, metadataLoader));
        return (SingleFileMetadataMaps) atomicReference.get();
    }

    /* JADX INFO: renamed from: f */
    private static Phonemetadata.PhoneMetadataCollection m87484f(InputStream inputStream) throws Throwable {
        ObjectInputStream objectInputStream = null;
        try {
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(inputStream);
                try {
                    Phonemetadata.PhoneMetadataCollection phoneMetadataCollection = new Phonemetadata.PhoneMetadataCollection();
                    try {
                        phoneMetadataCollection.readExternal(objectInputStream2);
                        try {
                            objectInputStream2.close();
                        } catch (IOException e3) {
                            f92992b.log(Level.WARNING, "error closing input stream (ignored)", (Throwable) e3);
                        }
                        return phoneMetadataCollection;
                    } catch (IOException e4) {
                        throw new RuntimeException("cannot load/parse metadata", e4);
                    }
                } catch (Throwable th) {
                    th = th;
                    objectInputStream = objectInputStream2;
                    try {
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        } else {
                            inputStream.close();
                        }
                    } catch (IOException e5) {
                        f92992b.log(Level.WARNING, "error closing input stream (ignored)", (Throwable) e5);
                    }
                    throw th;
                }
            } catch (IOException e6) {
                throw new RuntimeException("cannot load/parse metadata", e6);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
