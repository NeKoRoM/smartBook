package kotlinx.serialization.json.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b+\u0010,R*\u00100\u001a\u00020&2\u0006\u0010)\u001a\u00020&8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010-\u001a\u0004\b+\u0010.\"\u0004\b/\u0010(¨\u00061"}, m150671d2 = {"Lkotlinx/serialization/json/internal/Composer;", "", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "writer", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", CampaignEx.JSON_KEY_AD_Q, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "", "v", "f", "(C)V", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)V", "", "h", "(F)V", "", "g", "(D)V", "", "e", "(B)V", "", "l", "(S)V", "", "i", "(I)V", "", "j", "(J)V", "", "m", "(Z)V", "value", C13832nb.f102296q, "a", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "Z", "()Z", "o", "writingFirst", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class Composer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InternalJsonWriter writer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean writingFirst;

    public Composer(InternalJsonWriter writer) {
        Intrinsics.m151744j(writer, "writer");
        this.writer = writer;
        this.writingFirst = true;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getWritingFirst() {
        return this.writingFirst;
    }

    /* JADX INFO: renamed from: b */
    public void mo160599b() {
        this.writingFirst = true;
    }

    /* JADX INFO: renamed from: c */
    public void mo160600c() {
        this.writingFirst = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo160601d() {
        this.writingFirst = false;
    }

    /* JADX INFO: renamed from: e */
    public void mo160602e(byte v2) {
        this.writer.writeLong(v2);
    }

    /* JADX INFO: renamed from: f */
    public final void m160603f(char v2) {
        this.writer.mo160623a(v2);
    }

    /* JADX INFO: renamed from: g */
    public void m160604g(double v2) {
        this.writer.mo160625c(String.valueOf(v2));
    }

    /* JADX INFO: renamed from: h */
    public void m160605h(float v2) {
        this.writer.mo160625c(String.valueOf(v2));
    }

    /* JADX INFO: renamed from: i */
    public void mo160606i(int v2) {
        this.writer.writeLong(v2);
    }

    /* JADX INFO: renamed from: j */
    public void mo160607j(long v2) {
        this.writer.writeLong(v2);
    }

    /* JADX INFO: renamed from: k */
    public final void m160608k(String v2) {
        Intrinsics.m151744j(v2, "v");
        this.writer.mo160625c(v2);
    }

    /* JADX INFO: renamed from: l */
    public void mo160609l(short v2) {
        this.writer.writeLong(v2);
    }

    /* JADX INFO: renamed from: m */
    public void m160610m(boolean v2) {
        this.writer.mo160625c(String.valueOf(v2));
    }

    /* JADX INFO: renamed from: n */
    public void mo160611n(String value) {
        Intrinsics.m151744j(value, "value");
        this.writer.mo160624b(value);
    }

    /* JADX INFO: renamed from: o */
    protected final void m160612o(boolean z2) {
        this.writingFirst = z2;
    }

    /* JADX INFO: renamed from: p */
    public void mo160613p() {
    }

    /* JADX INFO: renamed from: q */
    public void mo160614q() {
    }
}
