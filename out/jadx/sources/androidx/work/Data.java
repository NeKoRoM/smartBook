package androidx.work;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public final class Data {

    /* JADX INFO: renamed from: b */
    private static final String f48696b = Logger.m41906i("Data");

    /* JADX INFO: renamed from: c */
    public static final Data f48697c = new Builder().m41880a();

    /* JADX INFO: renamed from: a */
    Map f48698a;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private Map f48699a = new HashMap();

        /* JADX INFO: renamed from: a */
        public Data m41880a() throws Throwable {
            Data data = new Data(this.f48699a);
            Data.m41874m(data);
            return data;
        }

        /* JADX INFO: renamed from: b */
        public Builder m41881b(String str, Object obj) {
            if (obj == null) {
                this.f48699a.put(str, null);
            } else {
                Class<?> cls = obj.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    this.f48699a.put(str, obj);
                } else if (cls == boolean[].class) {
                    this.f48699a.put(str, Data.m41867a((boolean[]) obj));
                } else if (cls == byte[].class) {
                    this.f48699a.put(str, Data.m41868b((byte[]) obj));
                } else if (cls == int[].class) {
                    this.f48699a.put(str, Data.m41871e((int[]) obj));
                } else if (cls == long[].class) {
                    this.f48699a.put(str, Data.m41872f((long[]) obj));
                } else if (cls == float[].class) {
                    this.f48699a.put(str, Data.m41870d((float[]) obj));
                } else {
                    if (cls != double[].class) {
                        throw new IllegalArgumentException("Key " + str + " has invalid type " + cls);
                    }
                    this.f48699a.put(str, Data.m41869c((double[]) obj));
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m41882c(Data data) {
            m41883d(data.f48698a);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m41883d(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                m41881b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m41884e(String str, String str2) {
            this.f48699a.put(str, str2);
            return this;
        }
    }

    public Data(Data data) {
        this.f48698a = new HashMap(data.f48698a);
    }

    public Data(Map map) {
        this.f48698a = new HashMap(map);
    }

    /* JADX INFO: renamed from: a */
    public static Boolean[] m41867a(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i3 = 0; i3 < zArr.length; i3++) {
            boolArr[i3] = Boolean.valueOf(zArr[i3]);
        }
        return boolArr;
    }

    /* JADX INFO: renamed from: b */
    public static Byte[] m41868b(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr2[i3] = Byte.valueOf(bArr[i3]);
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static Double[] m41869c(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i3 = 0; i3 < dArr.length; i3++) {
            dArr2[i3] = Double.valueOf(dArr[i3]);
        }
        return dArr2;
    }

    /* JADX INFO: renamed from: d */
    public static Float[] m41870d(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            fArr2[i3] = Float.valueOf(fArr[i3]);
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: e */
    public static Integer[] m41871e(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            numArr[i3] = Integer.valueOf(iArr[i3]);
        }
        return numArr;
    }

    /* JADX INFO: renamed from: f */
    public static Long[] m41872f(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i3 = 0; i3 < jArr.length; i3++) {
            lArr[i3] = Long.valueOf(jArr[i3]);
        }
        return lArr;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static Data m41873g(byte[] bArr) throws Throwable {
        ObjectInputStream objectInputStream;
        Throwable e3;
        if (bArr.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        HashMap map = new HashMap();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ObjectInputStream objectInputStream2 = null;
        try {
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int i3 = objectInputStream.readInt(); i3 > 0; i3--) {
                            map.put(objectInputStream.readUTF(), objectInputStream.readObject());
                        }
                        try {
                            objectInputStream.close();
                        } catch (IOException e4) {
                            Log.e(f48696b, "Error in Data#fromByteArray: ", e4);
                        }
                        byteArrayInputStream.close();
                    } catch (IOException e5) {
                        e3 = e5;
                        Log.e(f48696b, "Error in Data#fromByteArray: ", e3);
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e6) {
                                Log.e(f48696b, "Error in Data#fromByteArray: ", e6);
                            }
                        }
                        byteArrayInputStream.close();
                    } catch (ClassNotFoundException e7) {
                        e3 = e7;
                        Log.e(f48696b, "Error in Data#fromByteArray: ", e3);
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        byteArrayInputStream.close();
                    }
                } catch (IOException e8) {
                    Log.e(f48696b, "Error in Data#fromByteArray: ", e8);
                }
            } catch (IOException e9) {
                e = e9;
                Throwable th = e;
                objectInputStream = null;
                e3 = th;
                Log.e(f48696b, "Error in Data#fromByteArray: ", e3);
                if (objectInputStream != null) {
                    objectInputStream.close();
                }
                byteArrayInputStream.close();
                return new Data(map);
            } catch (ClassNotFoundException e10) {
                e = e10;
                Throwable th2 = e;
                objectInputStream = null;
                e3 = th2;
                Log.e(f48696b, "Error in Data#fromByteArray: ", e3);
                if (objectInputStream != null) {
                    objectInputStream.close();
                }
                byteArrayInputStream.close();
                return new Data(map);
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                    try {
                        objectInputStream2.close();
                    } catch (IOException e11) {
                        Log.e(f48696b, "Error in Data#fromByteArray: ", e11);
                    }
                }
                try {
                    byteArrayInputStream.close();
                    throw th;
                } catch (IOException e12) {
                    Log.e(f48696b, "Error in Data#fromByteArray: ", e12);
                    throw th;
                }
            }
            return new Data(map);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m41874m(Data data) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeInt(data.m41879l());
                    for (Map.Entry entry : data.f48698a.entrySet()) {
                        objectOutputStream2.writeUTF((String) entry.getKey());
                        objectOutputStream2.writeObject(entry.getValue());
                    }
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e3) {
                        Log.e(f48696b, "Error in Data#toByteArray: ", e3);
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e4) {
                        Log.e(f48696b, "Error in Data#toByteArray: ", e4);
                    }
                    if (byteArrayOutputStream.size() <= 10240) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                } catch (IOException e5) {
                    e = e5;
                    objectOutputStream = objectOutputStream2;
                    Log.e(f48696b, "Error in Data#toByteArray: ", e);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e6) {
                            Log.e(f48696b, "Error in Data#toByteArray: ", e6);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e7) {
                        Log.e(f48696b, "Error in Data#toByteArray: ", e7);
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e8) {
                            Log.e(f48696b, "Error in Data#toByteArray: ", e8);
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException e9) {
                        Log.e(f48696b, "Error in Data#toByteArray: ", e9);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e = e10;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Data.class != obj.getClass()) {
            return false;
        }
        Data data = (Data) obj;
        Set<String> setKeySet = this.f48698a.keySet();
        if (!setKeySet.equals(data.f48698a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f48698a.get(str);
            Object obj3 = data.f48698a.get(str);
            if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public boolean m41875h(String str, boolean z2) {
        Object obj = this.f48698a.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z2;
    }

    public int hashCode() {
        return this.f48698a.hashCode() * 31;
    }

    /* JADX INFO: renamed from: i */
    public float m41876i(String str, float f3) {
        Object obj = this.f48698a.get(str);
        return obj instanceof Float ? ((Float) obj).floatValue() : f3;
    }

    /* JADX INFO: renamed from: j */
    public Map m41877j() {
        return Collections.unmodifiableMap(this.f48698a);
    }

    /* JADX INFO: renamed from: k */
    public String m41878k(String str) {
        Object obj = this.f48698a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m41879l() {
        return this.f48698a.size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        if (!this.f48698a.isEmpty()) {
            for (String str : this.f48698a.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = this.f48698a.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
