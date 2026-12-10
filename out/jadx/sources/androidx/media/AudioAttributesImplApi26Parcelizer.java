package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f38606a = (AudioAttributes) versionedParcel.m41249r(audioAttributesImplApi26.f38606a, 1);
        audioAttributesImplApi26.f38607b = versionedParcel.m41247p(audioAttributesImplApi26.f38607b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, VersionedParcel versionedParcel) {
        versionedParcel.mo41255x(false, false);
        versionedParcel.m41229H(audioAttributesImplApi26.f38606a, 1);
        versionedParcel.m41227F(audioAttributesImplApi26.f38607b, 2);
    }
}
