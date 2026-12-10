package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f38609a = versionedParcel.m41247p(audioAttributesImplBase.f38609a, 1);
        audioAttributesImplBase.f38610b = versionedParcel.m41247p(audioAttributesImplBase.f38610b, 2);
        audioAttributesImplBase.f38611c = versionedParcel.m41247p(audioAttributesImplBase.f38611c, 3);
        audioAttributesImplBase.f38612d = versionedParcel.m41247p(audioAttributesImplBase.f38612d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.mo41255x(false, false);
        versionedParcel.m41227F(audioAttributesImplBase.f38609a, 1);
        versionedParcel.m41227F(audioAttributesImplBase.f38610b, 2);
        versionedParcel.m41227F(audioAttributesImplBase.f38611c, 3);
        versionedParcel.m41227F(audioAttributesImplBase.f38612d, 4);
    }
}
