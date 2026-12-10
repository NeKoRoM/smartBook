package androidx.media;

import android.util.Log;
import androidx.annotation.RestrictTo;
import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public int f38609a;

    /* JADX INFO: renamed from: b */
    public int f38610b;

    /* JADX INFO: renamed from: c */
    public int f38611c;

    /* JADX INFO: renamed from: d */
    public int f38612d;

    /* JADX INFO: loaded from: classes.dex */
    static class Builder implements AudioAttributesImpl.Builder {

        /* JADX INFO: renamed from: a */
        private int f38613a = 0;

        /* JADX INFO: renamed from: b */
        private int f38614b = 0;

        /* JADX INFO: renamed from: c */
        private int f38615c = 0;

        /* JADX INFO: renamed from: d */
        private int f38616d = -1;

        Builder() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX INFO: renamed from: c */
        private Builder m31634c(int i3) {
            switch (i3) {
                case 0:
                    this.f38614b = 1;
                    break;
                case 1:
                    this.f38614b = 4;
                    break;
                case 2:
                    this.f38614b = 4;
                    break;
                case 3:
                    this.f38614b = 2;
                    break;
                case 4:
                    this.f38614b = 4;
                    break;
                case 5:
                    this.f38614b = 4;
                    break;
                case 6:
                    this.f38614b = 1;
                    this.f38615c |= 4;
                    break;
                case 7:
                    this.f38615c = 1 | this.f38615c;
                    this.f38614b = 4;
                    break;
                case 8:
                    this.f38614b = 4;
                    break;
                case 9:
                    this.f38614b = 4;
                    break;
                case 10:
                    this.f38614b = 1;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i3 + " for AudioAttributesCompat");
                    break;
            }
            this.f38613a = AudioAttributesImplBase.m31630e(i3);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        public AudioAttributesImpl build() {
            return new AudioAttributesImplBase(this.f38614b, this.f38615c, this.f38613a, this.f38616d);
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Builder mo31624b(int i3) {
            if (i3 == 10) {
                throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            }
            this.f38616d = i3;
            return m31634c(i3);
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Builder mo31623a(int i3) {
            switch (i3) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    this.f38613a = i3;
                    return this;
                case 16:
                    this.f38613a = 12;
                    return this;
                default:
                    this.f38613a = 0;
                    return this;
            }
        }
    }

    @RestrictTo
    public AudioAttributesImplBase() {
        this.f38609a = 0;
        this.f38610b = 0;
        this.f38611c = 0;
        this.f38612d = -1;
    }

    AudioAttributesImplBase(int i3, int i4, int i5, int i6) {
        this.f38610b = i3;
        this.f38611c = i4;
        this.f38609a = i5;
        this.f38612d = i6;
    }

    /* JADX INFO: renamed from: e */
    static int m31630e(int i3) {
        switch (i3) {
            case 0:
                return 2;
            case 1:
            case 7:
                return 13;
            case 2:
                return 6;
            case 3:
                return 1;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 2;
            case 8:
                return 3;
            case 9:
            default:
                return 0;
            case 10:
                return 11;
        }
    }

    @Override // androidx.media.AudioAttributesImpl
    /* JADX INFO: renamed from: a */
    public int mo31622a() {
        int i3 = this.f38612d;
        return i3 != -1 ? i3 : AudioAttributesCompat.m31615b(false, this.f38611c, this.f38609a);
    }

    /* JADX INFO: renamed from: b */
    public int m31631b() {
        return this.f38610b;
    }

    /* JADX INFO: renamed from: c */
    public int m31632c() {
        int i3 = this.f38611c;
        int iMo31622a = mo31622a();
        if (iMo31622a == 6) {
            i3 |= 4;
        } else if (iMo31622a == 7) {
            i3 |= 1;
        }
        return i3 & FloatWebTemplateView.FLOAT_MINI_CARD;
    }

    /* JADX INFO: renamed from: d */
    public int m31633d() {
        return this.f38609a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f38610b == audioAttributesImplBase.m31631b() && this.f38611c == audioAttributesImplBase.m31632c() && this.f38609a == audioAttributesImplBase.m31633d() && this.f38612d == audioAttributesImplBase.f38612d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f38610b), Integer.valueOf(this.f38611c), Integer.valueOf(this.f38609a), Integer.valueOf(this.f38612d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f38612d != -1) {
            sb.append(" stream=");
            sb.append(this.f38612d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m31616c(this.f38609a));
        sb.append(" content=");
        sb.append(this.f38610b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f38611c).toUpperCase());
        return sb.toString();
    }
}
