package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f38606a = (AudioAttributes) versionedParcel.m41249r(audioAttributesImplApi21.f38606a, 1);
        audioAttributesImplApi21.f38607b = versionedParcel.m41247p(audioAttributesImplApi21.f38607b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, VersionedParcel versionedParcel) {
        versionedParcel.mo41255x(false, false);
        versionedParcel.m41229H(audioAttributesImplApi21.f38606a, 1);
        versionedParcel.m41227F(audioAttributesImplApi21.f38607b, 2);
    }
}
