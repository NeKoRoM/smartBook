package com.google.android.exoplayer2.source.rtsp;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class RtspPlayResponse {

    /* JADX INFO: renamed from: a */
    public final int f78443a;

    /* JADX INFO: renamed from: b */
    public final RtspSessionTiming f78444b;

    /* JADX INFO: renamed from: c */
    public final ImmutableList f78445c;

    public RtspPlayResponse(int i3, RtspSessionTiming rtspSessionTiming, List list) {
        this.f78443a = i3;
        this.f78444b = rtspSessionTiming;
        this.f78445c = ImmutableList.m80205u(list);
    }
}
