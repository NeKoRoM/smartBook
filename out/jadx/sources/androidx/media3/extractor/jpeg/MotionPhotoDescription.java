package androidx.media3.extractor.jpeg;

import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class MotionPhotoDescription {

    /* JADX INFO: renamed from: a */
    public final long f44263a;

    /* JADX INFO: renamed from: b */
    public final List f44264b;

    public static final class ContainerItem {

        /* JADX INFO: renamed from: a */
        public final String f44265a;

        /* JADX INFO: renamed from: b */
        public final String f44266b;

        /* JADX INFO: renamed from: c */
        public final long f44267c;

        /* JADX INFO: renamed from: d */
        public final long f44268d;

        public ContainerItem(String str, String str2, long j3, long j4) {
            this.f44265a = str;
            this.f44266b = str2;
            this.f44267c = j3;
            this.f44268d = j4;
        }
    }

    public MotionPhotoDescription(long j3, List list) {
        this.f44263a = j3;
        this.f44264b = list;
    }

    /* JADX INFO: renamed from: a */
    public MotionPhotoMetadata m37458a(long j3) {
        long j4;
        if (this.f44264b.size() < 2) {
            return null;
        }
        long j5 = j3;
        long j6 = -1;
        long j7 = -1;
        long j8 = -1;
        long j9 = -1;
        boolean z2 = false;
        for (int size = this.f44264b.size() - 1; size >= 0; size--) {
            ContainerItem containerItem = (ContainerItem) this.f44264b.get(size);
            boolean zEquals = MimeTypes.VIDEO_MP4.equals(containerItem.f44265a) | z2;
            if (size == 0) {
                j5 -= containerItem.f44268d;
                j4 = 0;
            } else {
                j4 = j5 - containerItem.f44267c;
            }
            long j10 = j5;
            j5 = j4;
            if (!zEquals || j5 == j10) {
                z2 = zEquals;
            } else {
                j9 = j10 - j5;
                j8 = j5;
                z2 = false;
            }
            if (size == 0) {
                j6 = j5;
                j7 = j10;
            }
        }
        if (j8 == -1 || j9 == -1 || j6 == -1 || j7 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j6, j7, this.f44263a, j8, j9);
    }
}
