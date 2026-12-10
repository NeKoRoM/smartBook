package com.google.android.gms.internal.mlkit_translate;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
final class zzbu implements ObjectEncoderContext {
    private static final Charset zza = Charset.forName(C16907C.UTF8_NAME);
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final ObjectEncoder zzd;
    private OutputStream zze;
    private final Map zzf;
    private final Map zzg;
    private final ObjectEncoder zzh;
    private final zzby zzi = new zzby(this);

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a(C14170v8.h.f104159W);
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        zzb = builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("value");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        zzd = new ObjectEncoder() { // from class: com.google.android.gms.internal.mlkit_translate.zzbt
            @Override // com.google.firebase.encoders.ObjectEncoder
            public final void encode(Object obj, Object obj2) throws IOException {
                zzbu.zzg((Map.Entry) obj, (ObjectEncoderContext) obj2);
            }
        };
    }

    zzbu(OutputStream outputStream, Map map, Map map2, ObjectEncoder objectEncoder) {
        this.zze = outputStream;
        this.zzf = map;
        this.zzg = map2;
        this.zzh = objectEncoder;
    }

    static /* synthetic */ void zzg(Map.Entry entry, ObjectEncoderContext objectEncoderContext) throws IOException {
        objectEncoderContext.add(zzb, entry.getKey());
        objectEncoderContext.add(zzc, entry.getValue());
    }

    private static int zzh(FieldDescriptor fieldDescriptor) {
        zzbs zzbsVar = (zzbs) fieldDescriptor.m84957c(zzbs.class);
        if (zzbsVar != null) {
            return zzbsVar.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final long zzi(ObjectEncoder objectEncoder, Object obj) throws IOException {
        zzbp zzbpVar = new zzbp();
        try {
            OutputStream outputStream = this.zze;
            this.zze = zzbpVar;
            try {
                objectEncoder.encode(obj, this);
                this.zze = outputStream;
                long jZza = zzbpVar.zza();
                zzbpVar.close();
                return jZza;
            } catch (Throwable th) {
                this.zze = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zzbpVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static zzbs zzj(FieldDescriptor fieldDescriptor) {
        zzbs zzbsVar = (zzbs) fieldDescriptor.m84957c(zzbs.class);
        if (zzbsVar != null) {
            return zzbsVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final zzbu zzk(ObjectEncoder objectEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z2) throws IOException {
        long jZzi = zzi(objectEncoder, obj);
        if (z2 && jZzi == 0) {
            return this;
        }
        zzn((zzh(fieldDescriptor) << 3) | 2);
        zzo(jZzi);
        objectEncoder.encode(obj, this);
        return this;
    }

    private final zzbu zzl(ValueEncoder valueEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z2) throws IOException {
        this.zzi.zza(fieldDescriptor, z2);
        valueEncoder.encode(obj, this.zzi);
        return this;
    }

    private static ByteBuffer zzm(int i3) {
        return ByteBuffer.allocate(i3).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void zzn(int i3) throws IOException {
        while (true) {
            int i4 = i3 & 127;
            if ((i3 & (-128)) == 0) {
                this.zze.write(i4);
                return;
            } else {
                this.zze.write(i4 | 128);
                i3 >>>= 7;
            }
        }
    }

    private final void zzo(long j3) throws IOException {
        while (true) {
            int i3 = ((int) j3) & 127;
            if (((-128) & j3) == 0) {
                this.zze.write(i3);
                return;
            } else {
                this.zze.write(i3 | 128);
                j3 >>>= 7;
            }
        }
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, double d3) throws IOException {
        zza(fieldDescriptor, d3, true);
        return this;
    }

    @NonNull
    public final ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, float f3) throws IOException {
        zzb(fieldDescriptor, f3, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, int i3) throws IOException {
        zzd(fieldDescriptor, i3, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, long j3) throws IOException {
        zze(fieldDescriptor, j3, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, @Nullable Object obj) throws IOException {
        zzc(fieldDescriptor, obj, true);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public final /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor fieldDescriptor, boolean z2) throws IOException {
        zzd(fieldDescriptor, z2 ? 1 : 0, true);
        return this;
    }

    @NonNull
    public final ObjectEncoderContext add(@NonNull String str, double d3) throws IOException {
        zza(FieldDescriptor.m84955d(str), d3, true);
        return this;
    }

    @NonNull
    public final ObjectEncoderContext add(@NonNull String str, int i3) throws IOException {
        zzd(FieldDescriptor.m84955d(str), i3, true);
        return this;
    }

    @NonNull
    public final ObjectEncoderContext add(@NonNull String str, long j3) throws IOException {
        zze(FieldDescriptor.m84955d(str), j3, true);
        return this;
    }

    @NonNull
    public final ObjectEncoderContext add(@NonNull String str, @Nullable Object obj) throws IOException {
        zzc(FieldDescriptor.m84955d(str), obj, true);
        return this;
    }

    @NonNull
    public final ObjectEncoderContext add(@NonNull String str, boolean z2) throws IOException {
        zzd(FieldDescriptor.m84955d(str), z2 ? 1 : 0, true);
        return this;
    }

    @NonNull
    public final ObjectEncoderContext inline(@Nullable Object obj) throws IOException {
        zzf(obj);
        return this;
    }

    @NonNull
    public final ObjectEncoderContext nested(@NonNull FieldDescriptor fieldDescriptor) throws IOException {
        throw new EncodingException("nested() is not implemented for protobuf encoding.");
    }

    @NonNull
    public final ObjectEncoderContext nested(@NonNull String str) throws IOException {
        return nested(FieldDescriptor.m84955d(str));
    }

    final ObjectEncoderContext zza(@NonNull FieldDescriptor fieldDescriptor, double d3, boolean z2) throws IOException {
        if (z2 && d3 == 0.0d) {
            return this;
        }
        zzn((zzh(fieldDescriptor) << 3) | 1);
        this.zze.write(zzm(8).putDouble(d3).array());
        return this;
    }

    final ObjectEncoderContext zzb(@NonNull FieldDescriptor fieldDescriptor, float f3, boolean z2) throws IOException {
        if (z2 && f3 == 0.0f) {
            return this;
        }
        zzn((zzh(fieldDescriptor) << 3) | 5);
        this.zze.write(zzm(4).putFloat(f3).array());
        return this;
    }

    final ObjectEncoderContext zzc(@NonNull FieldDescriptor fieldDescriptor, @Nullable Object obj, boolean z2) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z2 || charSequence.length() != 0) {
                    zzn((zzh(fieldDescriptor) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(zza);
                    zzn(bytes.length);
                    this.zze.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    zzc(fieldDescriptor, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    zzk(zzd, fieldDescriptor, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    zza(fieldDescriptor, ((Double) obj).doubleValue(), z2);
                    return this;
                }
                if (obj instanceof Float) {
                    zzb(fieldDescriptor, ((Float) obj).floatValue(), z2);
                    return this;
                }
                if (obj instanceof Number) {
                    zze(fieldDescriptor, ((Number) obj).longValue(), z2);
                    return this;
                }
                if (obj instanceof Boolean) {
                    zzd(fieldDescriptor, ((Boolean) obj).booleanValue() ? 1 : 0, z2);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    ObjectEncoder objectEncoder = (ObjectEncoder) this.zzf.get(obj.getClass());
                    if (objectEncoder != null) {
                        zzk(objectEncoder, fieldDescriptor, obj, z2);
                        return this;
                    }
                    ValueEncoder valueEncoder = (ValueEncoder) this.zzg.get(obj.getClass());
                    if (valueEncoder != null) {
                        zzl(valueEncoder, fieldDescriptor, obj, z2);
                        return this;
                    }
                    if (obj instanceof zzbq) {
                        zzd(fieldDescriptor, ((zzbq) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        zzd(fieldDescriptor, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    zzk(this.zzh, fieldDescriptor, obj, z2);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z2 || bArr.length != 0) {
                    zzn((zzh(fieldDescriptor) << 3) | 2);
                    zzn(bArr.length);
                    this.zze.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final zzbu zzd(@NonNull FieldDescriptor fieldDescriptor, int i3, boolean z2) throws IOException {
        if (!z2 || i3 != 0) {
            zzbs zzbsVarZzj = zzj(fieldDescriptor);
            int iOrdinal = zzbsVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzbsVarZzj.zza() << 3);
                zzn(i3);
            } else if (iOrdinal == 1) {
                zzn(zzbsVarZzj.zza() << 3);
                zzn((i3 + i3) ^ (i3 >> 31));
            } else if (iOrdinal == 2) {
                zzn((zzbsVarZzj.zza() << 3) | 5);
                this.zze.write(zzm(4).putInt(i3).array());
            }
        }
        return this;
    }

    final zzbu zze(@NonNull FieldDescriptor fieldDescriptor, long j3, boolean z2) throws IOException {
        if (!z2 || j3 != 0) {
            zzbs zzbsVarZzj = zzj(fieldDescriptor);
            int iOrdinal = zzbsVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzbsVarZzj.zza() << 3);
                zzo(j3);
            } else if (iOrdinal == 1) {
                zzn(zzbsVarZzj.zza() << 3);
                zzo((j3 >> 63) ^ (j3 + j3));
            } else if (iOrdinal == 2) {
                zzn((zzbsVarZzj.zza() << 3) | 1);
                this.zze.write(zzm(8).putLong(j3).array());
            }
        }
        return this;
    }

    final zzbu zzf(@Nullable Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.zzf.get(obj.getClass());
        if (objectEncoder == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        objectEncoder.encode(obj, this);
        return this;
    }
}
