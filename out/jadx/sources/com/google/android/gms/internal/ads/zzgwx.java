package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgwx;
import com.google.android.gms.internal.ads.zzgwy;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import p000a.C0000a;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zzgwx<MessageType extends zzgwy<MessageType, BuilderType>, BuilderType extends zzgwx<MessageType, BuilderType>> implements zzhah {
    private String zza(String str) {
        return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
    }

    private static <T> void zzb(Iterable<T> iterable, List<? super T> list) {
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            }
            if (list instanceof zzhat) {
                ((zzhat) list).zze(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    zzc(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i3 = 0; i3 < size3; i3++) {
            C0000a.b bVar = (Object) list2.get(i3);
            if (bVar == null) {
                zzc(list, size2);
            }
            list.add(bVar);
        }
    }

    protected static zzhbm zzbb(zzhai zzhaiVar) {
        return new zzhbm(zzhaiVar);
    }

    @Deprecated
    protected static <T> void zzbc(Iterable<T> iterable, Collection<? super T> collection) {
        zzbd(iterable, (List) collection);
    }

    protected static <T> void zzbd(Iterable<T> iterable, List<? super T> list) {
        byte[] bArr = zzgzk.zzb;
        iterable.getClass();
        if (!(iterable instanceof zzgzu)) {
            if (iterable instanceof zzhar) {
                list.addAll((Collection) iterable);
                return;
            } else {
                zzb(iterable, list);
                return;
            }
        }
        List listZza = ((zzgzu) iterable).zza();
        zzgzu zzgzuVar = (zzgzu) list;
        int size = list.size();
        for (Object obj : listZza) {
            if (obj == null) {
                String str = "Element at index " + (zzgzuVar.size() - size) + " is null.";
                int size2 = zzgzuVar.size();
                while (true) {
                    size2--;
                    if (size2 < size) {
                        throw new NullPointerException(str);
                    }
                    zzgzuVar.remove(size2);
                }
            } else if (obj instanceof zzgxp) {
                zzgzuVar.zzb();
            } else if (obj instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj;
                zzgxp.zzv(bArr2, 0, bArr2.length);
                zzgzuVar.zzb();
            } else {
                zzgzuVar.add((String) obj);
            }
        }
    }

    private static void zzc(List<?> list, int i3) {
        String str = "Element at index " + (list.size() - i3) + " is null.";
        int size = list.size();
        while (true) {
            size--;
            if (size < i3) {
                throw new NullPointerException(str);
            }
            list.remove(size);
        }
    }

    @Override // 
    public abstract BuilderType zzaP();

    protected abstract BuilderType zzaD(MessageType messagetype);

    public BuilderType zzaE(zzgxp zzgxpVar) throws zzgzm {
        try {
            zzgxv zzgxvVarZzl = zzgxpVar.zzl();
            zzaR(zzgxvVarZzl);
            zzgxvVarZzl.zzy(0);
            return this;
        } catch (zzgzm e3) {
            throw e3;
        } catch (IOException e4) {
            throw new RuntimeException(zza("ByteString"), e4);
        }
    }

    /* JADX INFO: renamed from: zzaF, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaR(zzgxv zzgxvVar) throws IOException {
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        return (BuilderType) zzaW(zzgxvVar, zzgyh.zza);
    }

    /* JADX INFO: renamed from: zzaG, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaS(zzhai zzhaiVar) {
        if (zzbt().getClass().isInstance(zzhaiVar)) {
            return (BuilderType) zzaD((zzgwy) zzhaiVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public BuilderType zzaH(InputStream inputStream) throws IOException {
        zzgxv zzgxvVarZzG = zzgxv.zzG(inputStream, 4096);
        zzaR(zzgxvVarZzG);
        zzgxvVarZzG.zzy(0);
        return this;
    }

    /* JADX INFO: renamed from: zzaI, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaU(byte[] bArr) throws zzgzm {
        return (BuilderType) zzaZ(bArr, 0, bArr.length);
    }

    public BuilderType zzaJ(zzgxp zzgxpVar, zzgyh zzgyhVar) throws zzgzm {
        try {
            zzgxv zzgxvVarZzl = zzgxpVar.zzl();
            zzaW(zzgxvVarZzl, zzgyhVar);
            zzgxvVarZzl.zzy(0);
            return this;
        } catch (zzgzm e3) {
            throw e3;
        } catch (IOException e4) {
            throw new RuntimeException(zza("ByteString"), e4);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaK, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType zzaW(zzgxv zzgxvVar, zzgyh zzgyhVar) throws IOException;

    public BuilderType zzaL(InputStream inputStream, zzgyh zzgyhVar) throws IOException {
        zzgxv zzgxvVarZzG = zzgxv.zzG(inputStream, 4096);
        zzaW(zzgxvVarZzG, zzgyhVar);
        zzgxvVarZzG.zzy(0);
        return this;
    }

    /* JADX INFO: renamed from: zzaM, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaY(byte[] bArr, zzgyh zzgyhVar) throws zzgzm {
        return (BuilderType) zzba(bArr, 0, bArr.length, zzgyhVar);
    }

    @Override // 
    /* JADX INFO: renamed from: zzaN, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaZ(byte[] bArr, int i3, int i4) throws zzgzm {
        try {
            zzgxv zzgxvVarZzH = zzgxv.zzH(bArr, i3, i4, false);
            zzaR(zzgxvVarZzH);
            zzgxvVarZzH.zzy(0);
            return this;
        } catch (zzgzm e3) {
            throw e3;
        } catch (IOException e4) {
            throw new RuntimeException(zza("byte array"), e4);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaO, reason: merged with bridge method [inline-methods] */
    public BuilderType zzba(byte[] bArr, int i3, int i4, zzgyh zzgyhVar) throws zzgzm {
        try {
            zzgxv zzgxvVarZzH = zzgxv.zzH(bArr, i3, i4, false);
            zzaW(zzgxvVarZzH, zzgyhVar);
            zzgxvVarZzH.zzy(0);
            return this;
        } catch (zzgzm e3) {
            throw e3;
        } catch (IOException e4) {
            throw new RuntimeException(zza("byte array"), e4);
        }
    }

    public /* bridge */ /* synthetic */ zzhah zzaQ(zzgxp zzgxpVar) throws zzgzm {
        zzaE(zzgxpVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhah zzaT(InputStream inputStream) throws IOException {
        zzaH(inputStream);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhah zzaV(zzgxp zzgxpVar, zzgyh zzgyhVar) throws zzgzm {
        zzaJ(zzgxpVar, zzgyhVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhah zzaX(InputStream inputStream, zzgyh zzgyhVar) throws IOException {
        zzaL(inputStream, zzgyhVar);
        return this;
    }

    public boolean zzbe(InputStream inputStream) throws IOException {
        int i3 = zzgyh.zzb;
        int i4 = zzhas.zza;
        return zzbf(inputStream, zzgyh.zza);
    }

    public boolean zzbf(InputStream inputStream, zzgyh zzgyhVar) throws IOException {
        int i3 = inputStream.read();
        if (i3 == -1) {
            return false;
        }
        zzaL(new zzgww(inputStream, zzgxv.zzE(i3, inputStream)), zzgyhVar);
        return true;
    }
}
