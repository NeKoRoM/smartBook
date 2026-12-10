package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.MediaItem;
import com.google.common.collect.ImmutableMap;
import com.json.C12918ad;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class CmcdConfiguration {

    /* JADX INFO: renamed from: a */
    public final String f79977a;

    /* JADX INFO: renamed from: b */
    public final String f79978b;

    /* JADX INFO: renamed from: c */
    public final RequestConfig f79979c;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CmcdKey {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface Factory {

        /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.CmcdConfiguration$Factory$1 */
        /* JADX INFO: loaded from: classes2.dex */
        class C101901 implements RequestConfig {
            @Override // com.google.android.exoplayer2.upstream.CmcdConfiguration.RequestConfig
            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean mo73236a(String str) {
                return AbstractC10199c.m73410c(this, str);
            }

            @Override // com.google.android.exoplayer2.upstream.CmcdConfiguration.RequestConfig
            /* JADX INFO: renamed from: b */
            public /* synthetic */ ImmutableMap mo73237b() {
                return AbstractC10199c.m73408a(this);
            }

            @Override // com.google.android.exoplayer2.upstream.CmcdConfiguration.RequestConfig
            /* JADX INFO: renamed from: c */
            public /* synthetic */ int mo73238c(int i3) {
                return AbstractC10199c.m73409b(this, i3);
            }
        }

        /* JADX INFO: renamed from: a */
        CmcdConfiguration m73235a(MediaItem mediaItem);
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HeaderKey {
    }

    public interface RequestConfig {
        /* JADX INFO: renamed from: a */
        boolean mo73236a(String str);

        /* JADX INFO: renamed from: b */
        ImmutableMap mo73237b();

        /* JADX INFO: renamed from: c */
        int mo73238c(int i3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m73224a() {
        return this.f79979c.mo73236a(TtmlNode.TAG_BR);
    }

    /* JADX INFO: renamed from: b */
    public boolean m73225b() {
        return this.f79979c.mo73236a("bl");
    }

    /* JADX INFO: renamed from: c */
    public boolean m73226c() {
        return this.f79979c.mo73236a(BidResponsedEx.KEY_CID);
    }

    /* JADX INFO: renamed from: d */
    public boolean m73227d() {
        return this.f79979c.mo73236a("rtp");
    }

    /* JADX INFO: renamed from: e */
    public boolean m73228e() {
        return this.f79979c.mo73236a("mtp");
    }

    /* JADX INFO: renamed from: f */
    public boolean m73229f() {
        return this.f79979c.mo73236a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
    }

    /* JADX INFO: renamed from: g */
    public boolean m73230g() {
        return this.f79979c.mo73236a("ot");
    }

    /* JADX INFO: renamed from: h */
    public boolean m73231h() {
        return this.f79979c.mo73236a(C12918ad.f95408L0);
    }

    /* JADX INFO: renamed from: i */
    public boolean m73232i() {
        return this.f79979c.mo73236a("st");
    }

    /* JADX INFO: renamed from: j */
    public boolean m73233j() {
        return this.f79979c.mo73236a("sf");
    }

    /* JADX INFO: renamed from: k */
    public boolean m73234k() {
        return this.f79979c.mo73236a("tb");
    }
}
