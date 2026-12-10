package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class AudioAttributesCompat implements VersionedParcelable {

    /* JADX INFO: renamed from: b */
    private static final SparseIntArray f38601b;

    /* JADX INFO: renamed from: c */
    static boolean f38602c;

    /* JADX INFO: renamed from: d */
    private static final int[] f38603d;

    /* JADX INFO: renamed from: a */
    public AudioAttributesImpl f38604a;

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AttributeContentType {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AttributeUsage {
    }

    /* JADX INFO: loaded from: classes.dex */
    static abstract class AudioManagerHidden {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        final AudioAttributesImpl.Builder f38605a;

        public Builder() {
            if (AudioAttributesCompat.f38602c) {
                this.f38605a = new AudioAttributesImplBase.Builder();
            } else if (Build.VERSION.SDK_INT >= 26) {
                this.f38605a = new AudioAttributesImplApi26.Builder();
            } else {
                this.f38605a = new AudioAttributesImplApi21.Builder();
            }
        }

        /* JADX INFO: renamed from: a */
        public AudioAttributesCompat m31619a() {
            return new AudioAttributesCompat(this.f38605a.build());
        }

        /* JADX INFO: renamed from: b */
        public Builder m31620b(int i3) {
            this.f38605a.mo31624b(i3);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m31621c(int i3) {
            this.f38605a.mo31623a(i3);
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38601b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f38603d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    @RestrictTo
    public AudioAttributesCompat() {
    }

    AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f38604a = audioAttributesImpl;
    }

    /* JADX INFO: renamed from: b */
    static int m31615b(boolean z2, int i3, int i4) {
        if ((i3 & 1) == 1) {
            return z2 ? 1 : 7;
        }
        if ((i3 & 4) == 4) {
            return z2 ? 0 : 6;
        }
        switch (i4) {
            case 0:
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z2 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z2) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i4 + " in audio attributes");
        }
    }

    /* JADX INFO: renamed from: c */
    static String m31616c(int i3) {
        switch (i3) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i3;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    /* JADX INFO: renamed from: d */
    public static AudioAttributesCompat m31617d(Object obj) {
        if (f38602c) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 26 ? new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj)) : new AudioAttributesCompat(new AudioAttributesImplApi21((AudioAttributes) obj));
    }

    /* JADX INFO: renamed from: a */
    public int m31618a() {
        return this.f38604a.mo31622a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f38604a;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f38604a == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f38604a);
    }

    public int hashCode() {
        return this.f38604a.hashCode();
    }

    public String toString() {
        return this.f38604a.toString();
    }
}
