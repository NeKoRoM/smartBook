package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
@RestrictTo
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public AudioAttributes f38606a;

    /* JADX INFO: renamed from: b */
    public int f38607b;

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Builder implements AudioAttributesImpl.Builder {

        /* JADX INFO: renamed from: a */
        final AudioAttributes.Builder f38608a = new AudioAttributes.Builder();

        Builder() {
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        public AudioAttributesImpl build() {
            return new AudioAttributesImplApi21(this.f38608a.build());
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Builder mo31624b(int i3) {
            this.f38608a.setLegacyStreamType(i3);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Builder mo31623a(int i3) {
            if (i3 == 16) {
                i3 = 12;
            }
            this.f38608a.setUsage(i3);
            return this;
        }
    }

    @RestrictTo
    public AudioAttributesImplApi21() {
        this.f38607b = -1;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i3) {
        this.f38606a = audioAttributes;
        this.f38607b = i3;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* JADX INFO: renamed from: a */
    public int mo31622a() {
        int i3 = this.f38607b;
        return i3 != -1 ? i3 : AudioAttributesCompat.m31615b(false, m31625b(), m31626c());
    }

    /* JADX INFO: renamed from: b */
    public int m31625b() {
        return this.f38606a.getFlags();
    }

    /* JADX INFO: renamed from: c */
    public int m31626c() {
        return this.f38606a.getUsage();
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f38606a.equals(((AudioAttributesImplApi21) obj).f38606a);
        }
        return false;
    }

    public int hashCode() {
        return this.f38606a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f38606a;
    }
}
