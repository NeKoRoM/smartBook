package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.monetization.ads.instream.view.InstreamMuteView;
import com.monetization.ads.video.playback.view.ExtendedVideoAdControlsContainer;
import com.yandex.mobile.ads.C21220R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ay */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C21300ay {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fj0 f150146a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rm1<ExtendedVideoAdControlsContainer> f150147b;

    public C21300ay(@NotNull fj0 instreamDesign) {
        Intrinsics.m151744j(instreamDesign, "instreamDesign");
        this.f150146a = instreamDesign;
        this.f150147b = new rm1<>();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final x32 m134121a(@NotNull Context context, @NotNull ViewGroup rootView) {
        int i3;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(rootView, "rootView");
        fj0 instreamDesign = this.f150146a;
        Intrinsics.m151744j(instreamDesign, "instreamDesign");
        int iOrdinal = instreamDesign.ordinal();
        if (iOrdinal == 0) {
            i3 = C21220R.layout.monetization_ads_internal_instream_skin_v1;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = C21220R.layout.monetization_ads_internal_instream_skin_v2;
        }
        this.f150147b.getClass();
        ExtendedVideoAdControlsContainer extendedVideoAdControlsContainer = (ExtendedVideoAdControlsContainer) rm1.m140390a(context, ExtendedVideoAdControlsContainer.class, i3, rootView);
        if (extendedVideoAdControlsContainer == null) {
            return null;
        }
        ImageView imageView = (ImageView) extendedVideoAdControlsContainer.findViewById(C21220R.id.sponsored_image);
        ImageView imageView2 = (ImageView) extendedVideoAdControlsContainer.findViewById(C21220R.id.favicon);
        TextView textView = (TextView) extendedVideoAdControlsContainer.findViewById(C21220R.id.call_to_action);
        ImageView imageView3 = (ImageView) extendedVideoAdControlsContainer.findViewById(C21220R.id.instream_call_to_action);
        InstreamMuteView instreamMuteView = (InstreamMuteView) extendedVideoAdControlsContainer.findViewById(C21220R.id.instream_mute);
        ProgressBar progressBar = (ProgressBar) extendedVideoAdControlsContainer.findViewById(C21220R.id.instream_progress_display_view);
        View viewFindViewById = extendedVideoAdControlsContainer.findViewById(C21220R.id.instream_skip);
        TextView textView2 = (TextView) extendedVideoAdControlsContainer.findViewById(C21220R.id.domain);
        TextView textView3 = (TextView) extendedVideoAdControlsContainer.findViewById(C21220R.id.sponsored);
        TextView textView4 = (TextView) extendedVideoAdControlsContainer.findViewById(C21220R.id.ad_position);
        ImageView imageView4 = (ImageView) extendedVideoAdControlsContainer.findViewById(C21220R.id.trademark_icon);
        TextView textView5 = (TextView) extendedVideoAdControlsContainer.findViewById(C21220R.id.trademark_delimiter);
        View viewFindViewById2 = extendedVideoAdControlsContainer.findViewById(C21220R.id.instream_cta_container);
        ImageView imageView5 = (ImageView) extendedVideoAdControlsContainer.findViewById(C21220R.id.feedback);
        TextView textView6 = (TextView) extendedVideoAdControlsContainer.findViewById(C21220R.id.timer_value);
        return new x32(new x32.C22729a(extendedVideoAdControlsContainer).m142640d(imageView).m142634b(imageView2).m142635b(textView).m142628a(imageView3).m142631a((yy0) instreamMuteView).m142629a(progressBar).m142633b(viewFindViewById).m142644e(textView3).m142638c(textView2).m142630a(textView4).m142643e(imageView4).m142646f(textView5).m142641d(textView6).m142627a(viewFindViewById2).m142637c(imageView5).m142648g((TextView) extendedVideoAdControlsContainer.findViewById(C21220R.id.warning)), 0);
    }
}
