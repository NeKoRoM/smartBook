package com.p346my.target;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: renamed from: com.my.target.w */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC18083w {

    /* JADX INFO: renamed from: com.my.target.w$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117232a(float f3);

        /* JADX INFO: renamed from: a */
        void mo117233a(float f3, float f4);

        /* JADX INFO: renamed from: a */
        void mo117234a(String str);

        /* JADX INFO: renamed from: d */
        void mo117236d();

        /* JADX INFO: renamed from: e */
        void mo117237e();

        /* JADX INFO: renamed from: f */
        void mo117238f();

        /* JADX INFO: renamed from: k */
        void mo117241k();

        /* JADX INFO: renamed from: m */
        void mo117242m();

        /* JADX INFO: renamed from: o */
        void mo117244o();

        void onVideoCompleted();
    }

    /* JADX INFO: renamed from: a */
    void mo116956a();

    /* JADX INFO: renamed from: a */
    void mo116957a(Uri uri, Context context);

    /* JADX INFO: renamed from: a */
    void mo116958a(Uri uri, C18099x c18099x);

    /* JADX INFO: renamed from: a */
    void mo116960a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo116961a(C18099x c18099x);

    /* JADX INFO: renamed from: b */
    void mo116962b();

    /* JADX INFO: renamed from: c */
    boolean mo116963c();

    /* JADX INFO: renamed from: d */
    void mo116964d();

    void destroy();

    /* JADX INFO: renamed from: e */
    void mo116965e();

    /* JADX INFO: renamed from: f */
    boolean mo116966f();

    /* JADX INFO: renamed from: g */
    void mo116967g();

    float getDuration();

    Uri getUri();

    /* JADX INFO: renamed from: h */
    boolean mo116968h();

    /* JADX INFO: renamed from: i */
    void mo116969i();

    boolean isPlaying();

    /* JADX INFO: renamed from: j */
    long mo116970j();

    void pause();

    void seekTo(long j3);

    void setVolume(float f3);

    void stop();
}
