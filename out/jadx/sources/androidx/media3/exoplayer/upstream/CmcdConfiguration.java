package androidx.media3.exoplayer.upstream;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import com.google.common.collect.ImmutableListMultimap;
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
@UnstableApi
public final class CmcdConfiguration {

    /* JADX INFO: renamed from: a */
    public final String f43373a;

    /* JADX INFO: renamed from: b */
    public final String f43374b;

    /* JADX INFO: renamed from: c */
    public final RequestConfig f43375c;

    /* JADX INFO: renamed from: d */
    public final int f43376d;

    /* JADX INFO: loaded from: classes12.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CmcdKey {
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DataTransmissionMode {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface Factory {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory$1 */
        /* JADX INFO: loaded from: classes2.dex */
        class C30201 implements RequestConfig {
            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean mo36694a(String str) {
                return AbstractC3027c.m36818c(this, str);
            }

            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            /* JADX INFO: renamed from: b */
            public /* synthetic */ ImmutableListMultimap mo36695b() {
                return AbstractC3027c.m36816a(this);
            }

            @Override // androidx.media3.exoplayer.upstream.CmcdConfiguration.RequestConfig
            /* JADX INFO: renamed from: c */
            public /* synthetic */ int mo36696c(int i3) {
                return AbstractC3027c.m36817b(this, i3);
            }
        }

        /* JADX INFO: renamed from: a */
        CmcdConfiguration m36693a(MediaItem mediaItem);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HeaderKey {
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface RequestConfig {
        /* JADX INFO: renamed from: a */
        boolean mo36694a(String str);

        /* JADX INFO: renamed from: b */
        ImmutableListMultimap mo36695b();

        /* JADX INFO: renamed from: c */
        int mo36696c(int i3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m36676a() {
        return this.f43375c.mo36694a(TtmlNode.TAG_BR);
    }

    /* JADX INFO: renamed from: b */
    public boolean m36677b() {
        return this.f43375c.mo36694a("bl");
    }

    /* JADX INFO: renamed from: c */
    public boolean m36678c() {
        return this.f43375c.mo36694a("bs");
    }

    /* JADX INFO: renamed from: d */
    public boolean m36679d() {
        return this.f43375c.mo36694a(BidResponsedEx.KEY_CID);
    }

    /* JADX INFO: renamed from: e */
    public boolean m36680e() {
        return this.f43375c.mo36694a("dl");
    }

    /* JADX INFO: renamed from: f */
    public boolean m36681f() {
        return this.f43375c.mo36694a("rtp");
    }

    /* JADX INFO: renamed from: g */
    public boolean m36682g() {
        return this.f43375c.mo36694a("mtp");
    }

    /* JADX INFO: renamed from: h */
    public boolean m36683h() {
        return this.f43375c.mo36694a("nor");
    }

    /* JADX INFO: renamed from: i */
    public boolean m36684i() {
        return this.f43375c.mo36694a("nrr");
    }

    /* JADX INFO: renamed from: j */
    public boolean m36685j() {
        return this.f43375c.mo36694a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
    }

    /* JADX INFO: renamed from: k */
    public boolean m36686k() {
        return this.f43375c.mo36694a("ot");
    }

    /* JADX INFO: renamed from: l */
    public boolean m36687l() {
        return this.f43375c.mo36694a("pr");
    }

    /* JADX INFO: renamed from: m */
    public boolean m36688m() {
        return this.f43375c.mo36694a(C12918ad.f95408L0);
    }

    /* JADX INFO: renamed from: n */
    public boolean m36689n() {
        return this.f43375c.mo36694a("su");
    }

    /* JADX INFO: renamed from: o */
    public boolean m36690o() {
        return this.f43375c.mo36694a("st");
    }

    /* JADX INFO: renamed from: p */
    public boolean m36691p() {
        return this.f43375c.mo36694a("sf");
    }

    /* JADX INFO: renamed from: q */
    public boolean m36692q() {
        return this.f43375c.mo36694a("tb");
    }
}
