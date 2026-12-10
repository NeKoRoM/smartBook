package com.p346my.target.nativeads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC17887l;
import com.p346my.target.AbstractC17985q;
import com.p346my.target.C17843i6;
import com.p346my.target.C17904m;
import com.p346my.target.C17975p6;
import com.p346my.target.C18024s5;
import com.p346my.target.C18074v6;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.IAdLoadingError;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class NativeBannerAdLoader extends BaseAd {

    @Nullable
    private AbstractC17887l adFactory;

    @NonNull
    private final Context appContext;

    @Nullable
    private final MenuFactory menuFactory;

    @Nullable
    private OnLoad onLoad;

    /* JADX INFO: loaded from: classes9.dex */
    public interface OnLoad {
        void onLoad(@NonNull List<NativeBannerAd> list);
    }

    private NativeBannerAdLoader(int i3, int i4, @NonNull Context context, @Nullable MenuFactory menuFactory) {
        super(i3, "nativebanner");
        int iMax = Math.max(i4, 1);
        if (iMax != i4) {
            AbstractC17864ja.m117087a("NativeBannerAdLoader: Invalid bannersCount < 1, bannersCount set to " + iMax);
        }
        this.adConfig.setBannersCount(iMax);
        this.adConfig.setMediationEnabled(false);
        this.appContext = context.getApplicationContext();
        this.menuFactory = menuFactory;
        AbstractC17864ja.m117090c("Native banner ad loader created. Version - 5.22.1");
    }

    private void handleResult(@Nullable C18074v6 c18074v6, @Nullable IAdLoadingError iAdLoadingError) {
        OnLoad onLoad;
        ArrayList arrayList;
        if (this.onLoad == null) {
            return;
        }
        List<C17843i6> listM118069c = c18074v6 == null ? null : c18074v6.m118069c();
        if (listM118069c == null || listM118069c.size() < 1) {
            onLoad = this.onLoad;
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            for (C17843i6 c17843i6 : listM118069c) {
                NativeBannerAd nativeBannerAd = new NativeBannerAd(this.adConfig.getSlotId(), this.menuFactory, this.appContext);
                nativeBannerAd.setCachePolicy(this.adConfig.getCachePolicy());
                nativeBannerAd.setBanner(c17843i6);
                arrayList.add(nativeBannerAd);
            }
            onLoad = this.onLoad;
        }
        onLoad.onLoad(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$0(AbstractC17887l abstractC17887l, C18074v6 c18074v6, C17904m c17904m) {
        if (abstractC17887l == this.adFactory) {
            this.adFactory = null;
            handleResult(c18074v6, c17904m);
        }
    }

    @NonNull
    public static NativeBannerAdLoader newLoader(int i3, int i4, @NonNull Context context) {
        return new NativeBannerAdLoader(i3, i4, context, null);
    }

    @NonNull
    public static NativeBannerAdLoader newLoader(int i3, int i4, @NonNull Context context, @NonNull MenuFactory menuFactory) {
        return new NativeBannerAdLoader(i3, i4, context, menuFactory);
    }

    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    @NonNull
    @UiThread
    public NativeBannerAdLoader load() {
        C18024s5 c18024s5M117904a = this.metricFactory.m117904a();
        final AbstractC17887l abstractC17887lM117601a = C17975p6.m117601a(new C17975p6.b(), this.adConfig, this.metricFactory);
        this.adFactory = abstractC17887lM117601a;
        abstractC17887lM117601a.m117189a(new AbstractC17887l.b() { // from class: com.my.target.nativeads.e
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f128671a.lambda$load$0(abstractC17887lM117601a, (C18074v6) abstractC17985q, c17904m);
            }
        }).mo117190a(c18024s5M117904a, this.appContext);
        return this;
    }

    public void setCachePolicy(int i3) {
        this.adConfig.setCachePolicy(i3);
    }

    @NonNull
    @UiThread
    public NativeBannerAdLoader setOnLoad(@Nullable OnLoad onLoad) {
        this.onLoad = onLoad;
        return this;
    }
}
