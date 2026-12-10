package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.manifest.RangedUri;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface DashSegmentIndex {
    /* JADX INFO: renamed from: a */
    long mo71323a(long j3, long j4);

    /* JADX INFO: renamed from: b */
    long mo71324b(long j3, long j4);

    /* JADX INFO: renamed from: c */
    long mo71325c(long j3, long j4);

    /* JADX INFO: renamed from: d */
    long mo71326d(long j3, long j4);

    /* JADX INFO: renamed from: e */
    long mo71327e(long j3);

    /* JADX INFO: renamed from: f */
    long mo71328f();

    /* JADX INFO: renamed from: g */
    RangedUri mo71329g(long j3);

    long getTimeUs(long j3);

    /* JADX INFO: renamed from: h */
    boolean mo71330h();

    /* JADX INFO: renamed from: i */
    long mo71331i(long j3, long j4);
}
