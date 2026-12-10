package kotlinx.serialization.json.internal;

import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lkotlinx/serialization/json/internal/ComposerWithPrettyPrint;", "Lkotlinx/serialization/json/internal/Composer;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "writer", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;Lkotlinx/serialization/json/Json;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", CampaignEx.JSON_KEY_AD_Q, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "Lkotlinx/serialization/json/Json;", "", "I", AppLovinEventTypes.USER_COMPLETED_LEVEL, "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComposerWithPrettyPrint extends Composer {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int level;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerWithPrettyPrint(InternalJsonWriter writer, Json json) {
        super(writer);
        Intrinsics.m151744j(writer, "writer");
        Intrinsics.m151744j(json, "json");
        this.json = json;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: b */
    public void mo160599b() {
        m160612o(true);
        this.level++;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: c */
    public void mo160600c() {
        m160612o(false);
        m160608k("\n");
        int i3 = this.level;
        for (int i4 = 0; i4 < i3; i4++) {
            m160608k(this.json.getConfiguration().getPrettyPrintIndent());
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: d */
    public void mo160601d() {
        if (getWritingFirst()) {
            m160612o(false);
        } else {
            mo160600c();
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: p */
    public void mo160613p() {
        m160603f(' ');
    }

    @Override // kotlinx.serialization.json.internal.Composer
    /* JADX INFO: renamed from: q */
    public void mo160614q() {
        this.level--;
    }
}
