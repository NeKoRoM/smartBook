package androidx.media3.extractor.text;

import androidx.media3.common.util.UnstableApi;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public class CuesWithTiming {

    /* JADX INFO: renamed from: a */
    public final ImmutableList f44825a;

    /* JADX INFO: renamed from: b */
    public final long f44826b;

    /* JADX INFO: renamed from: c */
    public final long f44827c;

    /* JADX INFO: renamed from: d */
    public final long f44828d;

    public CuesWithTiming(List list, long j3, long j4) {
        this.f44825a = ImmutableList.m80205u(list);
        this.f44826b = j3;
        this.f44827c = j4;
        long j5 = C16907C.TIME_UNSET;
        if (j3 != C16907C.TIME_UNSET && j4 != C16907C.TIME_UNSET) {
            j5 = j3 + j4;
        }
        this.f44828d = j5;
    }
}
