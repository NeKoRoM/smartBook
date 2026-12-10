package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgyr;
import com.google.android.gms.internal.ads.zzgyx;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzgyx<MessageType extends zzgyx<MessageType, BuilderType>, BuilderType extends zzgyr<MessageType, BuilderType>> extends zzgwy<MessageType, BuilderType> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Class<?>, zzgyx<?, ?>> zzc = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzd = -1;
    protected zzhbo zzt = zzhbo.zzc();

    protected static zzgyz zzbA() {
        return zzgxf.zzd();
    }

    protected static zzgyz zzbB(zzgyz zzgyzVar) {
        int size = zzgyzVar.size();
        return zzgyzVar.zzf(size == 0 ? 10 : size + size);
    }

    protected static zzgza zzbC() {
        return zzgye.zze();
    }

    protected static zzgza zzbD(zzgza zzgzaVar) {
        int size = zzgzaVar.size();
        return zzgzaVar.zzf(size == 0 ? 10 : size + size);
    }

    protected static zzgze zzbE() {
        return zzgyo.zze();
    }

    protected static zzgze zzbF(zzgze zzgzeVar) {
        int size = zzgzeVar.size();
        return zzgzeVar.zzf(size == 0 ? 10 : size + size);
    }

    protected static zzgzf zzbG() {
        return zzgyy.zzg();
    }

    protected static zzgzf zzbH(zzgzf zzgzfVar) {
        int size = zzgzfVar.size();
        return zzgzfVar.zzf(size == 0 ? 10 : size + size);
    }

    protected static zzgzi zzbI() {
        return zzgzx.zzh();
    }

    protected static zzgzi zzbJ(zzgzi zzgziVar) {
        int size = zzgziVar.size();
        return zzgziVar.zzf(size == 0 ? 10 : size + size);
    }

    protected static <E> zzgzj<E> zzbK() {
        return zzhat.zzd();
    }

    protected static <E> zzgzj<E> zzbL(zzgzj<E> zzgzjVar) {
        int size = zzgzjVar.size();
        return zzgzjVar.zzf(size == 0 ? 10 : size + size);
    }

    static Object zzbR(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e3);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object zzbS(zzhai zzhaiVar, String str, Object[] objArr) {
        return new zzhau(zzhaiVar, str, objArr);
    }

    static Method zzbT(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e3);
        }
    }

    public static <ContainingType extends zzhai, Type> zzgyv<ContainingType, Type> zzbe(ContainingType containingtype, zzhai zzhaiVar, zzgzc zzgzcVar, int i3, zzhca zzhcaVar, boolean z2, Class cls) {
        return new zzgyv<>(containingtype, Collections.emptyList(), zzhaiVar, new zzgyu(zzgzcVar, i3, zzhcaVar, true, z2), cls);
    }

    public static <ContainingType extends zzhai, Type> zzgyv<ContainingType, Type> zzbf(ContainingType containingtype, Type type, zzhai zzhaiVar, zzgzc zzgzcVar, int i3, zzhca zzhcaVar, Class cls) {
        return new zzgyv<>(containingtype, type, zzhaiVar, new zzgyu(zzgzcVar, i3, zzhcaVar, false, false), cls);
    }

    static <T extends zzgyx> T zzbh(Class<T> cls) {
        zzgyx<?, ?> zzgyxVarZzbt = zzc.get(cls);
        if (zzgyxVarZzbt == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzgyxVarZzbt = zzc.get(cls);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException("Class initialization cannot fail.", e3);
            }
        }
        if (zzgyxVarZzbt == null) {
            zzgyxVarZzbt = ((zzgyx) zzhbu.zzg(cls)).zzbt();
            if (zzgyxVarZzbt == null) {
                throw new IllegalStateException();
            }
            zzc.put(cls, zzgyxVarZzbt);
        }
        return zzgyxVarZzbt;
    }

    protected static <T extends zzgyx<T, ?>> T zzbk(T t2, InputStream inputStream) throws zzgzm {
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        T t3 = (T) zzg(t2, inputStream, zzgyh.zza);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbl(T t2, InputStream inputStream, zzgyh zzgyhVar) throws zzgzm {
        T t3 = (T) zzg(t2, inputStream, zzgyhVar);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbm(T t2, zzgxp zzgxpVar) throws zzgzm {
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        T t3 = (T) zzbr(t2, zzgxpVar, zzgyh.zza);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbn(T t2, zzgxv zzgxvVar) throws zzgzm {
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        return (T) zzbs(t2, zzgxvVar, zzgyh.zza);
    }

    protected static <T extends zzgyx<T, ?>> T zzbo(T t2, InputStream inputStream) throws zzgzm {
        zzgxv zzgxvVarZzG = zzgxv.zzG(inputStream, 4096);
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        T t3 = (T) zzbz(t2, zzgxvVarZzG, zzgyh.zza);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbp(T t2, ByteBuffer byteBuffer) throws zzgzm {
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        return (T) zzbv(t2, byteBuffer, zzgyh.zza);
    }

    protected static <T extends zzgyx<T, ?>> T zzbq(T t2, byte[] bArr) throws zzgzm {
        int length = bArr.length;
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        T t3 = (T) zzi(t2, bArr, 0, length, zzgyh.zza);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbr(T t2, zzgxp zzgxpVar, zzgyh zzgyhVar) throws zzgzm {
        T t3 = (T) zzh(t2, zzgxpVar, zzgyhVar);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbs(T t2, zzgxv zzgxvVar, zzgyh zzgyhVar) throws zzgzm {
        T t3 = (T) zzbz(t2, zzgxvVar, zzgyhVar);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbu(T t2, InputStream inputStream, zzgyh zzgyhVar) throws zzgzm {
        T t3 = (T) zzbz(t2, zzgxv.zzG(inputStream, 4096), zzgyhVar);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbv(T t2, ByteBuffer byteBuffer, zzgyh zzgyhVar) throws zzgzm {
        zzgxv zzgxvVarZzH;
        int i3 = zzgxv.zzd;
        boolean z2 = false;
        if (byteBuffer.hasArray()) {
            zzgxvVarZzH = zzgxv.zzH(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && zzhbu.zzB()) {
            zzgxvVarZzH = new zzgxt(byteBuffer, z2, null);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            zzgxvVarZzH = zzgxv.zzH(bArr, 0, iRemaining, true);
        }
        T t3 = (T) zzbs(t2, zzgxvVarZzH, zzgyhVar);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzbx(T t2, byte[] bArr, zzgyh zzgyhVar) throws zzgzm {
        T t3 = (T) zzi(t2, bArr, 0, bArr.length, zzgyhVar);
        zzf(t3);
        return t3;
    }

    protected static <T extends zzgyx<T, ?>> T zzby(T t2, zzgxv zzgxvVar) throws zzgzm {
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        return (T) zzbz(t2, zzgxvVar, zzgyh.zza);
    }

    static <T extends zzgyx<T, ?>> T zzbz(T t2, zzgxv zzgxvVar, zzgyh zzgyhVar) throws zzgzm {
        T t3 = (T) t2.zzbj();
        try {
            zzhbb zzhbbVarZzb = zzhas.zza().zzb(t3.getClass());
            zzhbbVarZzb.zzh(t3, zzgxw.zzq(zzgxvVar), zzgyhVar);
            zzhbbVarZzb.zzf(t3);
            return t3;
        } catch (zzgzm e3) {
            if (e3.zzb()) {
                throw new zzgzm(e3);
            }
            throw e3;
        } catch (zzhbm e4) {
            throw e4.zza();
        } catch (IOException e5) {
            if (e5.getCause() instanceof zzgzm) {
                throw ((zzgzm) e5.getCause());
            }
            throw new zzgzm(e5);
        } catch (RuntimeException e6) {
            if (e6.getCause() instanceof zzgzm) {
                throw ((zzgzm) e6.getCause());
            }
            throw e6;
        }
    }

    private int zzc(zzhbb<?> zzhbbVar) {
        if (zzhbbVar != null) {
            return zzhbbVar.zza(this);
        }
        return zzhas.zza().zzb(getClass()).zza(this);
    }

    protected static <T extends zzgyx> void zzcb(Class<T> cls, T t2) {
        t2.zzbX();
        zzc.put(cls, t2);
    }

    protected static final <T extends zzgyx<T, ?>> boolean zzce(T t2, boolean z2) {
        byte bByteValue = ((Byte) t2.zzbP(zzgyw.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzhas.zza().zzb(t2.getClass()).zzl(t2);
        if (z2) {
            t2.zzbQ(zzgyw.SET_MEMOIZED_IS_INITIALIZED, true != zZzl ? null : t2);
        }
        return zZzl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends zzgyt<MessageType, BuilderType>, BuilderType, T> zzgyv<MessageType, T> zzd(zzgyf<MessageType, T> zzgyfVar) {
        return (zzgyv) zzgyfVar;
    }

    private static <T extends zzgyx<T, ?>> T zzf(T t2) throws zzgzm {
        if (t2 == null || t2.zzbw()) {
            return t2;
        }
        throw t2.zzaP().zza();
    }

    private static <T extends zzgyx<T, ?>> T zzg(T t2, InputStream inputStream, zzgyh zzgyhVar) throws zzgzm {
        try {
            int i3 = inputStream.read();
            if (i3 == -1) {
                return null;
            }
            zzgxv zzgxvVarZzG = zzgxv.zzG(new zzgww(inputStream, zzgxv.zzE(i3, inputStream)), 4096);
            T t3 = (T) zzbz(t2, zzgxvVarZzG, zzgyhVar);
            zzgxvVarZzG.zzy(0);
            return t3;
        } catch (zzgzm e3) {
            if (e3.zzb()) {
                throw new zzgzm(e3);
            }
            throw e3;
        } catch (IOException e4) {
            throw new zzgzm(e4);
        }
    }

    private static <T extends zzgyx<T, ?>> T zzh(T t2, zzgxp zzgxpVar, zzgyh zzgyhVar) throws zzgzm {
        zzgxv zzgxvVarZzl = zzgxpVar.zzl();
        T t3 = (T) zzbz(t2, zzgxvVarZzl, zzgyhVar);
        zzgxvVarZzl.zzy(0);
        return t3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends zzgyx<T, ?>> T zzi(T t2, byte[] bArr, int i3, int i4, zzgyh zzgyhVar) throws zzgzm {
        if (i4 == 0) {
            return t2;
        }
        T t3 = (T) t2.zzbj();
        try {
            zzhbb zzhbbVarZzb = zzhas.zza().zzb(t3.getClass());
            zzhbbVarZzb.zzi(t3, bArr, i3, i3 + i4, new zzgxd(zzgyhVar));
            zzhbbVarZzb.zzf(t3);
            return t3;
        } catch (zzgzm e3) {
            if (e3.zzb()) {
                throw new zzgzm(e3);
            }
            throw e3;
        } catch (zzhbm e4) {
            throw e4.zza();
        } catch (IOException e5) {
            if (e5.getCause() instanceof zzgzm) {
                throw ((zzgzm) e5.getCause());
            }
            throw new zzgzm(e5);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private void zzj() {
        if (this.zzt == zzhbo.zzc()) {
            this.zzt = zzhbo.zzf();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzhas.zza().zzb(getClass()).zzk(this, (zzgyx) obj);
    }

    public int hashCode() {
        if (zzcf()) {
            return zzaW();
        }
        if (zzcd()) {
            zzcc(zzaW());
        }
        return zzaX();
    }

    public String toString() {
        return zzhak.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzgwy
    int zzaL() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzgwy
    int zzaM(zzhbb zzhbbVar) {
        if (!zzcf()) {
            if (zzaL() != Integer.MAX_VALUE) {
                return zzaL();
            }
            int iZzc = zzc(zzhbbVar);
            zzaS(iZzc);
            return iZzc;
        }
        int iZzc2 = zzc(zzhbbVar);
        if (iZzc2 >= 0) {
            return iZzc2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZzc2);
    }

    @Override // com.google.android.gms.internal.ads.zzgwy
    public zzhan zzaO() {
        throw new UnsupportedOperationException("Lite does not support the mutable API.");
    }

    @Override // com.google.android.gms.internal.ads.zzgwy
    void zzaS(int i3) {
        if (i3 >= 0) {
            this.zzd = i3 | (this.zzd & Integer.MIN_VALUE);
            return;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + i3);
    }

    int zzaW() {
        return zzhas.zza().zzb(getClass()).zzb(this);
    }

    int zzaX() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzhai
    public int zzaY() {
        return zzaM(null);
    }

    protected final <MessageType extends zzgyx<MessageType, BuilderType>, BuilderType extends zzgyr<MessageType, BuilderType>> BuilderType zzaZ() {
        return (BuilderType) zzbP(zzgyw.NEW_BUILDER);
    }

    public final zzhaq<MessageType> zzbN() {
        return (zzhaq) zzbP(zzgyw.GET_PARSER);
    }

    Object zzbO() throws Exception {
        return zzbP(zzgyw.BUILD_MESSAGE_INFO);
    }

    protected Object zzbP(zzgyw zzgywVar) {
        return zzde(zzgywVar, null, null);
    }

    protected Object zzbQ(zzgyw zzgywVar, Object obj) {
        return zzde(zzgywVar, obj, null);
    }

    void zzbU() {
        this.zzq = 0;
    }

    void zzbV() {
        zzaS(Integer.MAX_VALUE);
    }

    protected void zzbW() {
        zzhas.zza().zzb(getClass()).zzf(this);
        zzbX();
    }

    void zzbX() {
        this.zzd &= Integer.MAX_VALUE;
    }

    protected void zzbY(int i3, zzgxp zzgxpVar) {
        zzj();
        zzhbo zzhboVar = this.zzt;
        zzhboVar.zzg();
        if (i3 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        zzhboVar.zzj((i3 << 3) | 2, zzgxpVar);
    }

    protected final void zzbZ(zzhbo zzhboVar) {
        this.zzt = zzhbo.zze(this.zzt, zzhboVar);
    }

    protected final <MessageType extends zzgyx<MessageType, BuilderType>, BuilderType extends zzgyr<MessageType, BuilderType>> BuilderType zzba(MessageType messagetype) {
        BuilderType buildertype = (BuilderType) zzaZ();
        buildertype.zzbj(messagetype);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.ads.zzhai
    /* JADX INFO: renamed from: zzbb, reason: merged with bridge method [inline-methods] */
    public final BuilderType zzcZ() {
        return (BuilderType) zzbP(zzgyw.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: zzbc, reason: merged with bridge method [inline-methods] */
    public final BuilderType zzbM() {
        BuilderType buildertype = (BuilderType) zzbP(zzgyw.NEW_BUILDER);
        buildertype.zzbj(this);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.ads.zzhaj
    /* JADX INFO: renamed from: zzbi, reason: merged with bridge method [inline-methods] */
    public final MessageType zzbt() {
        return (MessageType) zzbP(zzgyw.GET_DEFAULT_INSTANCE);
    }

    MessageType zzbj() {
        return (MessageType) zzbP(zzgyw.NEW_MUTABLE_INSTANCE);
    }

    @Override // com.google.android.gms.internal.ads.zzhaj
    public final boolean zzbw() {
        return zzce(this, true);
    }

    protected void zzca(int i3, int i4) {
        zzj();
        zzhbo zzhboVar = this.zzt;
        zzhboVar.zzg();
        if (i3 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        zzhboVar.zzj(i3 << 3, Long.valueOf(i4));
    }

    void zzcc(int i3) {
        this.zzq = i3;
    }

    boolean zzcd() {
        return zzaX() == 0;
    }

    boolean zzcf() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    protected boolean zzcg(int i3, zzgxv zzgxvVar) throws IOException {
        if ((i3 & 7) == 4) {
            return false;
        }
        zzj();
        return this.zzt.zzm(i3, zzgxvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhai
    public void zzda(zzgyc zzgycVar) throws IOException {
        zzhas.zza().zzb(getClass()).zzj(this, zzgyd.zza(zzgycVar));
    }

    protected abstract Object zzde(zzgyw zzgywVar, Object obj, Object obj2);
}
