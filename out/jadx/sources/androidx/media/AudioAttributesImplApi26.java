package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
@RestrictTo
public class AudioAttributesImplApi26 extends AudioAttributesImplApi21 {

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Builder extends AudioAttributesImplApi21.Builder {
        Builder() {
        }

        @Override // androidx.media.AudioAttributesImplApi21.Builder, androidx.media.AudioAttributesImpl.Builder
        public AudioAttributesImpl build() {
            return new AudioAttributesImplApi26(this.f38608a.build());
        }

        @Override // androidx.media.AudioAttributesImplApi21.Builder
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Builder mo31623a(int i3) {
            this.f38608a.setUsage(i3);
            return this;
        }
    }

    @RestrictTo
    public AudioAttributesImplApi26() {
    }

    AudioAttributesImplApi26(AudioAttributes audioAttributes) {
        super(audioAttributes, -1);
    }
}
