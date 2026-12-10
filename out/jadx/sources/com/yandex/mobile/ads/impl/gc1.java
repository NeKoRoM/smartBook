package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.metadata.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface gc1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gc1$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C21663a implements InterfaceC21614fk {

        /* JADX INFO: renamed from: c */
        public static final C21663a f152743c = new C21663a(new c80.C21394a().m134743a());

        /* JADX INFO: renamed from: b */
        private final c80 f152744b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gc1$a$a */
        /* JADX INFO: loaded from: classes14.dex */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private final c80.C21394a f152745a = new c80.C21394a();

            /* JADX INFO: renamed from: a */
            public final a m136647a(int i3) {
                this.f152745a.m134742a(i3);
                return this;
            }

            /* JADX INFO: renamed from: a */
            public final a m136648a(C21663a c21663a) {
                this.f152745a.m134744a(c21663a.f152744b);
                return this;
            }

            /* JADX INFO: renamed from: a */
            public final a m136649a(boolean z2, int i3) {
                c80.C21394a c21394a = this.f152745a;
                if (z2) {
                    c21394a.m134742a(i3);
                } else {
                    c21394a.getClass();
                }
                return this;
            }

            /* JADX INFO: renamed from: a */
            public final a m136650a(int... iArr) {
                c80.C21394a c21394a = this.f152745a;
                c21394a.getClass();
                for (int i3 : iArr) {
                    c21394a.m134742a(i3);
                }
                return this;
            }

            /* JADX INFO: renamed from: a */
            public final C21663a m136651a() {
                return new C21663a(this.f152745a.m134743a());
            }
        }

        static {
            new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.rk2
                @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
                public final InterfaceC21614fk fromBundle(Bundle bundle) {
                    return gc1.C21663a.m136644a(bundle);
                }
            };
        }

        private C21663a(c80 c80Var) {
            this.f152744b = c80Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C21663a m136644a(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(Integer.toString(0, 36));
            if (integerArrayList == null) {
                return f152743c;
            }
            c80.C21394a c21394a = new c80.C21394a();
            for (int i3 = 0; i3 < integerArrayList.size(); i3++) {
                c21394a.m134742a(integerArrayList.get(i3).intValue());
            }
            return new C21663a(c21394a.m134743a());
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C21663a) {
                return this.f152744b.equals(((C21663a) obj).f152744b);
            }
            return false;
        }

        public final int hashCode() {
            return this.f152744b.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gc1$b */
    /* JADX INFO: loaded from: classes13.dex */
    public interface InterfaceC21664b {
        /* JADX INFO: renamed from: a */
        void mo136652a(int i3);

        /* JADX INFO: renamed from: a */
        void mo136653a(Metadata metadata);

        /* JADX INFO: renamed from: a */
        void mo136654a(ac1 ac1Var);

        /* JADX INFO: renamed from: a */
        void mo136655a(d82 d82Var);

        /* JADX INFO: renamed from: a */
        void mo136656a(C21663a c21663a);

        /* JADX INFO: renamed from: a */
        void mo136657a(C21665c c21665c, C21665c c21665c2, int i3);

        /* JADX INFO: renamed from: a */
        void mo136658a(C22280py c22280py);

        /* JADX INFO: renamed from: a */
        void mo136659a(@Nullable rr0 rr0Var, int i3);

        /* JADX INFO: renamed from: a */
        void mo136660a(sz1 sz1Var);

        /* JADX INFO: renamed from: a */
        void mo136661a(@Nullable t20 t20Var);

        /* JADX INFO: renamed from: a */
        void mo136662a(ur0 ur0Var);

        /* JADX INFO: renamed from: a */
        void mo136663a(C22580us c22580us);

        /* JADX INFO: renamed from: a */
        void mo136664a(boolean z2, int i3);

        /* JADX INFO: renamed from: b */
        void mo136665b(t20 t20Var);

        @Deprecated
        void onCues(List<C22460ss> list);

        void onIsLoadingChanged(boolean z2);

        void onIsPlayingChanged(boolean z2);

        void onPlayWhenReadyChanged(boolean z2, int i3);

        void onPlaybackStateChanged(int i3);

        void onPlaybackSuppressionReasonChanged(int i3);

        @Deprecated
        void onPlayerStateChanged(boolean z2, int i3);

        void onRenderedFirstFrame();

        void onSkipSilenceEnabledChanged(boolean z2);

        void onSurfaceSizeChanged(int i3, int i4);

        void onVolumeChanged(float f3);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gc1$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C21665c implements InterfaceC21614fk {

        /* JADX INFO: renamed from: b */
        @Nullable
        public final Object f152746b;

        /* JADX INFO: renamed from: c */
        public final int f152747c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public final rr0 f152748d;

        /* JADX INFO: renamed from: e */
        @Nullable
        public final Object f152749e;

        /* JADX INFO: renamed from: f */
        public final int f152750f;

        /* JADX INFO: renamed from: g */
        public final long f152751g;

        /* JADX INFO: renamed from: h */
        public final long f152752h;

        /* JADX INFO: renamed from: i */
        public final int f152753i;

        /* JADX INFO: renamed from: j */
        public final int f152754j;

        static {
            new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.tk2
                @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
                public final InterfaceC21614fk fromBundle(Bundle bundle) {
                    return gc1.C21665c.m136666a(bundle);
                }
            };
        }

        public C21665c(@Nullable Object obj, int i3, @Nullable rr0 rr0Var, @Nullable Object obj2, int i4, long j3, long j4, int i5, int i6) {
            this.f152746b = obj;
            this.f152747c = i3;
            this.f152748d = rr0Var;
            this.f152749e = obj2;
            this.f152750f = i4;
            this.f152751g = j3;
            this.f152752h = j4;
            this.f152753i = i5;
            this.f152754j = i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C21665c m136666a(Bundle bundle) {
            int i3 = bundle.getInt(Integer.toString(0, 36), -1);
            Bundle bundle2 = bundle.getBundle(Integer.toString(1, 36));
            return new C21665c(null, i3, bundle2 == null ? null : (rr0) rr0.f157881h.fromBundle(bundle2), null, bundle.getInt(Integer.toString(2, 36), -1), bundle.getLong(Integer.toString(3, 36), C16907C.TIME_UNSET), bundle.getLong(Integer.toString(4, 36), C16907C.TIME_UNSET), bundle.getInt(Integer.toString(5, 36), -1), bundle.getInt(Integer.toString(6, 36), -1));
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C21665c.class != obj.getClass()) {
                return false;
            }
            C21665c c21665c = (C21665c) obj;
            return this.f152747c == c21665c.f152747c && this.f152750f == c21665c.f152750f && this.f152751g == c21665c.f152751g && this.f152752h == c21665c.f152752h && this.f152753i == c21665c.f152753i && this.f152754j == c21665c.f152754j && e81.m135727a(this.f152746b, c21665c.f152746b) && e81.m135727a(this.f152749e, c21665c.f152749e) && e81.m135727a(this.f152748d, c21665c.f152748d);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f152746b, Integer.valueOf(this.f152747c), this.f152748d, this.f152749e, Integer.valueOf(this.f152750f), Long.valueOf(this.f152751g), Long.valueOf(this.f152752h), Integer.valueOf(this.f152753i), Integer.valueOf(this.f152754j)});
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    t20 mo136641a();

    /* JADX INFO: renamed from: a */
    void mo136642a(InterfaceC21664b interfaceC21664b);

    /* JADX INFO: renamed from: b */
    void mo136643b(InterfaceC21664b interfaceC21664b);

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    cy1 getCurrentTimeline();

    sz1 getCurrentTracks();

    long getDuration();

    boolean getPlayWhenReady();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    long getTotalBufferedDuration();

    @FloatRange
    float getVolume();

    boolean hasNextMediaItem();

    boolean hasPreviousMediaItem();

    boolean isCurrentMediaItemDynamic();

    boolean isCurrentMediaItemLive();

    boolean isCurrentMediaItemSeekable();

    boolean isPlayingAd();

    void prepare();

    void release();

    void setPlayWhenReady(boolean z2);

    void setVideoTextureView(@Nullable TextureView textureView);

    void setVolume(@FloatRange float f3);

    void stop();
}
