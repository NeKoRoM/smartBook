package androidx.compose.material3.tokens;

import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\bÁ\u0001\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001d\u0010\u0017\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u001a\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001d\u0010\u001d\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001d\u0010 \u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001d\u0010\"\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010$\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010'\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u001d\u0010*\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u001d\u0010,\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001d\u0010.\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001d\u00100\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001d\u00102\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001d\u00104\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b!\u0010\bR\u001d\u00106\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b#\u0010\bR\u001d\u00108\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b%\u0010\bR\u001d\u0010:\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b(\u0010\bR\u001d\u0010<\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b+\u0010\bR\u001d\u0010>\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b-\u0010\bR\u001d\u0010@\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b?\u0010\u0006\u001a\u0004\b/\u0010\bR\u001d\u0010B\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\b1\u0010\bR\u001d\u0010D\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\b3\u0010\bR\u001d\u0010F\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\b5\u0010\bR\u001d\u0010H\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\b7\u0010\bR\u001d\u0010J\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\b9\u0010\bR\u001d\u0010L\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\b;\u0010\bR\u001d\u0010N\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\b=\u0010\bR\u001d\u0010P\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\b?\u0010\bR\u001d\u0010R\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bA\u0010\bR\u001d\u0010S\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\bC\u0010\bR\u001d\u0010U\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bE\u0010\bR\u001d\u0010W\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bV\u0010\u0006\u001a\u0004\bG\u0010\bR\u001d\u0010Y\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bX\u0010\u0006\u001a\u0004\bI\u0010\bR\u001d\u0010[\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bZ\u0010\u0006\u001a\u0004\bK\u0010\bR\u001d\u0010]\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\\\u0010\u0006\u001a\u0004\bM\u0010\bR\u001d\u0010_\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\bO\u0010\bR\u001d\u0010a\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b`\u0010\u0006\u001a\u0004\bQ\u0010\bR\u001d\u0010c\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\b\u0006\u0010\bR\u001d\u0010e\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\bT\u0010\bR\u001d\u0010g\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bf\u0010\u0006\u001a\u0004\bV\u0010\bR\u001d\u0010i\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bh\u0010\u0006\u001a\u0004\bX\u0010\bR\u001d\u0010k\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\bZ\u0010\bR\u001d\u0010m\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\b\\\u0010\bR\u001d\u0010o\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bn\u0010\u0006\u001a\u0004\b^\u0010\bR\u001d\u0010q\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bp\u0010\u0006\u001a\u0004\b`\u0010\bR\u001d\u0010s\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\br\u0010\u0006\u001a\u0004\bb\u0010\bR\u001d\u0010u\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bt\u0010\u0006\u001a\u0004\bd\u0010\bR\u001d\u0010w\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bv\u0010\u0006\u001a\u0004\bf\u0010\bR\u001d\u0010y\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bx\u0010\u0006\u001a\u0004\bh\u0010\bR\u001d\u0010{\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bz\u0010\u0006\u001a\u0004\bj\u0010\bR\u001d\u0010}\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b|\u0010\u0006\u001a\u0004\bl\u0010\bR\u001d\u0010\u007f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b~\u0010\u0006\u001a\u0004\bn\u0010\bR\u001f\u0010\u0081\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u0080\u0001\u0010\u0006\u001a\u0004\bp\u0010\bR\u001f\u0010\u0083\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u0082\u0001\u0010\u0006\u001a\u0004\br\u0010\bR\u001f\u0010\u0085\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u0084\u0001\u0010\u0006\u001a\u0004\bt\u0010\bR\u001f\u0010\u0087\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u0086\u0001\u0010\u0006\u001a\u0004\bv\u0010\bR\u001f\u0010\u0089\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u0088\u0001\u0010\u0006\u001a\u0004\bx\u0010\bR\u001f\u0010\u008b\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u008a\u0001\u0010\u0006\u001a\u0004\bz\u0010\bR\u001f\u0010\u008d\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u008c\u0001\u0010\u0006\u001a\u0004\b|\u0010\bR\u001f\u0010\u008f\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u008e\u0001\u0010\u0006\u001a\u0004\b~\u0010\bR \u0010\u0091\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u0006\u001a\u0005\b\u0080\u0001\u0010\bR \u0010\u0093\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010\u0006\u001a\u0005\b\u0082\u0001\u0010\bR \u0010\u0095\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010\u0006\u001a\u0005\b\u0084\u0001\u0010\bR \u0010\u0097\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\u0006\u001a\u0005\b\u0086\u0001\u0010\bR \u0010\u0099\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010\u0006\u001a\u0005\b\u0088\u0001\u0010\bR \u0010\u009b\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\u0006\u001a\u0005\b\u008a\u0001\u0010\bR \u0010\u009d\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010\u0006\u001a\u0005\b\u008c\u0001\u0010\bR \u0010\u009f\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u009e\u0001\u0010\u0006\u001a\u0005\b\u008e\u0001\u0010\bR \u0010¡\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b \u0001\u0010\u0006\u001a\u0005\b\u0090\u0001\u0010\bR \u0010£\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¢\u0001\u0010\u0006\u001a\u0005\b\u0092\u0001\u0010\bR \u0010¥\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¤\u0001\u0010\u0006\u001a\u0005\b\u0094\u0001\u0010\bR \u0010§\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¦\u0001\u0010\u0006\u001a\u0005\b\u0096\u0001\u0010\bR \u0010©\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¨\u0001\u0010\u0006\u001a\u0005\b\u0098\u0001\u0010\bR \u0010«\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\bª\u0001\u0010\u0006\u001a\u0005\b\u009a\u0001\u0010\bR \u0010\u00ad\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¬\u0001\u0010\u0006\u001a\u0005\b\u009c\u0001\u0010\bR \u0010¯\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b®\u0001\u0010\u0006\u001a\u0005\b\u009e\u0001\u0010\bR \u0010±\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b°\u0001\u0010\u0006\u001a\u0005\b \u0001\u0010\bR \u0010³\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b²\u0001\u0010\u0006\u001a\u0005\b¢\u0001\u0010\bR \u0010µ\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b´\u0001\u0010\u0006\u001a\u0005\b¤\u0001\u0010\bR \u0010·\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¶\u0001\u0010\u0006\u001a\u0005\b¦\u0001\u0010\bR \u0010¹\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¸\u0001\u0010\u0006\u001a\u0005\b¨\u0001\u0010\bR \u0010»\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\bº\u0001\u0010\u0006\u001a\u0005\bª\u0001\u0010\bR \u0010½\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¼\u0001\u0010\u0006\u001a\u0005\b¬\u0001\u0010\bR \u0010¿\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¾\u0001\u0010\u0006\u001a\u0005\b®\u0001\u0010\bR \u0010Á\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\bÀ\u0001\u0010\u0006\u001a\u0005\b°\u0001\u0010\bR \u0010Ä\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\bÂ\u0001\u0010\u0006\u001a\u0005\bÃ\u0001\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Å\u0001"}, m150671d2 = {"Landroidx/compose/material3/tokens/PaletteTokens;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getBlack-0d7_KjU", "()J", "Black", "c", "getError0-0d7_KjU", "Error0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Error10", "e", "Error100", "f", "Error20", "g", "Error30", "h", "Error40", "i", "getError50-0d7_KjU", "Error50", "j", "getError60-0d7_KjU", "Error60", CampaignEx.JSON_KEY_AD_K, "getError70-0d7_KjU", "Error70", "l", "Error80", "m", "Error90", C13832nb.f102296q, "getError95-0d7_KjU", "Error95", "o", "getError99-0d7_KjU", "Error99", TtmlNode.TAG_P, "Neutral0", CampaignEx.JSON_KEY_AD_Q, "Neutral10", "r", "Neutral100", "s", "Neutral12", "t", "Neutral17", "u", "Neutral20", "v", "Neutral22", "w", "Neutral24", "x", "Neutral30", "y", "Neutral4", "z", "Neutral40", "A", "Neutral50", "B", "Neutral6", "C", "Neutral60", "D", "Neutral70", "E", "Neutral80", "F", "Neutral87", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Neutral90", "H", "Neutral92", "I", "Neutral94", "Neutral95", "K", "Neutral96", "L", "Neutral98", "M", "Neutral99", "N", "NeutralVariant0", "O", "NeutralVariant10", "P", "NeutralVariant100", "Q", "NeutralVariant20", "R", "NeutralVariant30", "S", "NeutralVariant40", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "NeutralVariant50", "U", "NeutralVariant60", "V", "NeutralVariant70", "W", "NeutralVariant80", "X", "NeutralVariant90", "Y", "NeutralVariant95", "Z", "NeutralVariant99", "a0", "Primary0", "b0", "Primary10", "c0", "Primary100", "d0", "Primary20", "e0", "Primary30", "f0", "Primary40", "g0", "Primary50", "h0", "Primary60", "i0", "Primary70", "j0", "Primary80", "k0", "Primary90", "l0", "Primary95", "m0", "Primary99", "n0", "Secondary0", "o0", "Secondary10", "p0", "Secondary100", "q0", "Secondary20", "r0", "Secondary30", "s0", "Secondary40", "t0", "Secondary50", "u0", "Secondary60", "v0", "Secondary70", "w0", "Secondary80", "x0", "Secondary90", "y0", "Secondary95", "z0", "Secondary99", "A0", "Tertiary0", "B0", "Tertiary10", "C0", "Tertiary100", "D0", "Tertiary20", "E0", "Tertiary30", "F0", "Tertiary40", "G0", "Tertiary50", "H0", "Tertiary60", "I0", "Tertiary70", "J0", "Tertiary80", "K0", "Tertiary90", "L0", "Tertiary95", "M0", "Tertiary99", "N0", "getWhite-0d7_KjU", "White", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PaletteTokens {

    /* JADX INFO: renamed from: a */
    public static final PaletteTokens f23924a = new PaletteTokens();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final long Black = ColorKt.m17851e(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final long Error0 = ColorKt.m17851e(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final long Error10 = ColorKt.m17851e(65, 14, 11, 0, 8, null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final long Error100 = ColorKt.m17851e(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final long Error20 = ColorKt.m17851e(96, 20, 16, 0, 8, null);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final long Error30 = ColorKt.m17851e(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 29, 24, 0, 8, null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final long Error40 = ColorKt.m17851e(179, 38, 30, 0, 8, null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final long Error50 = ColorKt.m17851e(220, 54, 46, 0, 8, null);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final long Error60 = ColorKt.m17851e(228, 105, 98, 0, 8, null);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final long Error70 = ColorKt.m17851e(236, 146, 142, 0, 8, null);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final long Error80 = ColorKt.m17851e(242, 184, 181, 0, 8, null);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final long Error90 = ColorKt.m17851e(249, 222, 220, 0, 8, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final long Error95 = ColorKt.m17851e(252, 238, 238, 0, 8, null);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final long Error99 = ColorKt.m17851e(255, 251, 249, 0, 8, null);

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final long Neutral0 = ColorKt.m17851e(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final long Neutral10 = ColorKt.m17851e(29, 27, 32, 0, 8, null);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final long Neutral100 = ColorKt.m17851e(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final long Neutral12 = ColorKt.m17851e(33, 31, 38, 0, 8, null);

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final long Neutral17 = ColorKt.m17851e(43, 41, 48, 0, 8, null);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final long Neutral20 = ColorKt.m17851e(50, 47, 53, 0, 8, null);

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final long Neutral22 = ColorKt.m17851e(54, 52, 59, 0, 8, null);

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final long Neutral24 = ColorKt.m17851e(59, 56, 62, 0, 8, null);

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final long Neutral30 = ColorKt.m17851e(72, 70, 76, 0, 8, null);

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final long Neutral4 = ColorKt.m17851e(15, 13, 19, 0, 8, null);

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final long Neutral40 = ColorKt.m17851e(96, 93, 100, 0, 8, null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final long Neutral50 = ColorKt.m17851e(121, 118, 125, 0, 8, null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final long Neutral6 = ColorKt.m17851e(20, 18, 24, 0, 8, null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final long Neutral60 = ColorKt.m17851e(147, 143, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, 8, null);

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final long Neutral70 = ColorKt.m17851e(174, 169, 177, 0, 8, null);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final long Neutral80 = ColorKt.m17851e(InterfaceC13347c3.c.b.f99504c, 197, InterfaceC13347c3.c.b.f99507f, 0, 8, null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final long Neutral87 = ColorKt.m17851e(222, 216, 225, 0, 8, null);

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final long Neutral90 = ColorKt.m17851e(230, 224, 233, 0, 8, null);

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final long Neutral92 = ColorKt.m17851e(236, 230, PsExtractor.VIDEO_STREAM_MASK, 0, 8, null);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final long Neutral94 = ColorKt.m17851e(243, 237, 247, 0, 8, null);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final long Neutral95 = ColorKt.m17851e(245, 239, 247, 0, 8, null);

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final long Neutral96 = ColorKt.m17851e(247, 242, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 0, 8, null);

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final long Neutral98 = ColorKt.m17851e(254, 247, 255, 0, 8, null);

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final long Neutral99 = ColorKt.m17851e(255, 251, 255, 0, 8, null);

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final long NeutralVariant0 = ColorKt.m17851e(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final long NeutralVariant10 = ColorKt.m17851e(29, 26, 34, 0, 8, null);

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final long NeutralVariant100 = ColorKt.m17851e(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final long NeutralVariant20 = ColorKt.m17851e(50, 47, 55, 0, 8, null);

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final long NeutralVariant30 = ColorKt.m17851e(73, 69, 79, 0, 8, null);

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final long NeutralVariant40 = ColorKt.m17851e(96, 93, 102, 0, 8, null);

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final long NeutralVariant50 = ColorKt.m17851e(121, 116, WebSocketProtocol.PAYLOAD_SHORT, 0, 8, null);

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final long NeutralVariant60 = ColorKt.m17851e(147, 143, 153, 0, 8, null);

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final long NeutralVariant70 = ColorKt.m17851e(174, 169, 180, 0, 8, null);

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final long NeutralVariant80 = ColorKt.m17851e(InterfaceC13347c3.c.b.f99504c, 196, 208, 0, 8, null);

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final long NeutralVariant90 = ColorKt.m17851e(231, 224, 236, 0, 8, null);

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private static final long NeutralVariant95 = ColorKt.m17851e(245, 238, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 0, 8, null);

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private static final long NeutralVariant99 = ColorKt.m17851e(255, 251, 254, 0, 8, null);

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private static final long Primary0 = ColorKt.m17851e(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private static final long Primary10 = ColorKt.m17851e(33, 0, 93, 0, 8, null);

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private static final long Primary100 = ColorKt.m17851e(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private static final long Primary20 = ColorKt.m17851e(56, 30, IronSourceConstants.FIRST_INSTANCE_RESULT, 0, 8, null);

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private static final long Primary30 = ColorKt.m17851e(79, 55, 139, 0, 8, null);

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private static final long Primary40 = ColorKt.m17851e(InterfaceC13347c3.d.b.f99513d, 80, 164, 0, 8, null);

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private static final long Primary50 = ColorKt.m17851e(127, InterfaceC13347c3.d.b.f99513d, 190, 0, 8, null);

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private static final long Primary60 = ColorKt.m17851e(154, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 219, 0, 8, null);

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private static final long Primary70 = ColorKt.m17851e(182, 157, 248, 0, 8, null);

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private static final long Primary80 = ColorKt.m17851e(208, 188, 255, 0, 8, null);

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private static final long Primary90 = ColorKt.m17851e(234, 221, 255, 0, 8, null);

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private static final long Primary95 = ColorKt.m17851e(246, 237, 255, 0, 8, null);

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private static final long Primary99 = ColorKt.m17851e(255, 251, 254, 0, 8, null);

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private static final long Secondary0 = ColorKt.m17851e(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private static final long Secondary10 = ColorKt.m17851e(29, 25, 43, 0, 8, null);

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private static final long Secondary100 = ColorKt.m17851e(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    private static final long Secondary20 = ColorKt.m17851e(51, 45, 65, 0, 8, null);

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    private static final long Secondary30 = ColorKt.m17851e(74, 68, 88, 0, 8, null);

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    private static final long Secondary40 = ColorKt.m17851e(98, 91, 113, 0, 8, null);

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    private static final long Secondary50 = ColorKt.m17851e(122, IronSourceConstants.FIRST_INSTANCE_RESULT, 137, 0, 8, null);

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    private static final long Secondary60 = ColorKt.m17851e(149, 141, 165, 0, 8, null);

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    private static final long Secondary70 = ColorKt.m17851e(176, 167, PsExtractor.AUDIO_STREAM, 0, 8, null);

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    private static final long Secondary80 = ColorKt.m17851e(204, 194, 220, 0, 8, null);

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    private static final long Secondary90 = ColorKt.m17851e(232, 222, 248, 0, 8, null);

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    private static final long Secondary95 = ColorKt.m17851e(246, 237, 255, 0, 8, null);

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    private static final long Secondary99 = ColorKt.m17851e(255, 251, 254, 0, 8, null);

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    private static final long Tertiary0 = ColorKt.m17851e(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
    private static final long Tertiary10 = ColorKt.m17851e(49, 17, 29, 0, 8, null);

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    private static final long Tertiary100 = ColorKt.m17851e(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
    private static final long Tertiary20 = ColorKt.m17851e(73, 37, 50, 0, 8, null);

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    private static final long Tertiary30 = ColorKt.m17851e(99, 59, 72, 0, 8, null);

    /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
    private static final long Tertiary40 = ColorKt.m17851e(125, 82, 96, 0, 8, null);

    /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
    private static final long Tertiary50 = ColorKt.m17851e(152, 105, 119, 0, 8, null);

    /* JADX INFO: renamed from: H0, reason: from kotlin metadata */
    private static final long Tertiary60 = ColorKt.m17851e(181, 131, 146, 0, 8, null);

    /* JADX INFO: renamed from: I0, reason: from kotlin metadata */
    private static final long Tertiary70 = ColorKt.m17851e(210, 157, 172, 0, 8, null);

    /* JADX INFO: renamed from: J0, reason: from kotlin metadata */
    private static final long Tertiary80 = ColorKt.m17851e(239, 184, 200, 0, 8, null);

    /* JADX INFO: renamed from: K0, reason: from kotlin metadata */
    private static final long Tertiary90 = ColorKt.m17851e(255, 216, 228, 0, 8, null);

    /* JADX INFO: renamed from: L0, reason: from kotlin metadata */
    private static final long Tertiary95 = ColorKt.m17851e(255, 236, 241, 0, 8, null);

    /* JADX INFO: renamed from: M0, reason: from kotlin metadata */
    private static final long Tertiary99 = ColorKt.m17851e(255, 251, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 0, 8, null);

    /* JADX INFO: renamed from: N0, reason: from kotlin metadata */
    private static final long White = ColorKt.m17851e(255, 255, 255, 0, 8, null);

    private PaletteTokens() {
    }

    /* JADX INFO: renamed from: A */
    public final long m14460A() {
        return Neutral94;
    }

    /* JADX INFO: renamed from: A0 */
    public final long m14461A0() {
        return Tertiary70;
    }

    /* JADX INFO: renamed from: B */
    public final long m14462B() {
        return Neutral95;
    }

    /* JADX INFO: renamed from: B0 */
    public final long m14463B0() {
        return Tertiary80;
    }

    /* JADX INFO: renamed from: C */
    public final long m14464C() {
        return Neutral96;
    }

    /* JADX INFO: renamed from: C0 */
    public final long m14465C0() {
        return Tertiary90;
    }

    /* JADX INFO: renamed from: D */
    public final long m14466D() {
        return Neutral98;
    }

    /* JADX INFO: renamed from: D0 */
    public final long m14467D0() {
        return Tertiary95;
    }

    /* JADX INFO: renamed from: E */
    public final long m14468E() {
        return Neutral99;
    }

    /* JADX INFO: renamed from: E0 */
    public final long m14469E0() {
        return Tertiary99;
    }

    /* JADX INFO: renamed from: F */
    public final long m14470F() {
        return NeutralVariant0;
    }

    /* JADX INFO: renamed from: G */
    public final long m14471G() {
        return NeutralVariant10;
    }

    /* JADX INFO: renamed from: H */
    public final long m14472H() {
        return NeutralVariant100;
    }

    /* JADX INFO: renamed from: I */
    public final long m14473I() {
        return NeutralVariant20;
    }

    /* JADX INFO: renamed from: J */
    public final long m14474J() {
        return NeutralVariant30;
    }

    /* JADX INFO: renamed from: K */
    public final long m14475K() {
        return NeutralVariant40;
    }

    /* JADX INFO: renamed from: L */
    public final long m14476L() {
        return NeutralVariant50;
    }

    /* JADX INFO: renamed from: M */
    public final long m14477M() {
        return NeutralVariant60;
    }

    /* JADX INFO: renamed from: N */
    public final long m14478N() {
        return NeutralVariant70;
    }

    /* JADX INFO: renamed from: O */
    public final long m14479O() {
        return NeutralVariant80;
    }

    /* JADX INFO: renamed from: P */
    public final long m14480P() {
        return NeutralVariant90;
    }

    /* JADX INFO: renamed from: Q */
    public final long m14481Q() {
        return NeutralVariant95;
    }

    /* JADX INFO: renamed from: R */
    public final long m14482R() {
        return NeutralVariant99;
    }

    /* JADX INFO: renamed from: S */
    public final long m14483S() {
        return Primary0;
    }

    /* JADX INFO: renamed from: T */
    public final long m14484T() {
        return Primary10;
    }

    /* JADX INFO: renamed from: U */
    public final long m14485U() {
        return Primary100;
    }

    /* JADX INFO: renamed from: V */
    public final long m14486V() {
        return Primary20;
    }

    /* JADX INFO: renamed from: W */
    public final long m14487W() {
        return Primary30;
    }

    /* JADX INFO: renamed from: X */
    public final long m14488X() {
        return Primary40;
    }

    /* JADX INFO: renamed from: Y */
    public final long m14489Y() {
        return Primary50;
    }

    /* JADX INFO: renamed from: Z */
    public final long m14490Z() {
        return Primary60;
    }

    /* JADX INFO: renamed from: a */
    public final long m14491a() {
        return Error10;
    }

    /* JADX INFO: renamed from: a0 */
    public final long m14492a0() {
        return Primary70;
    }

    /* JADX INFO: renamed from: b */
    public final long m14493b() {
        return Error100;
    }

    /* JADX INFO: renamed from: b0 */
    public final long m14494b0() {
        return Primary80;
    }

    /* JADX INFO: renamed from: c */
    public final long m14495c() {
        return Error20;
    }

    /* JADX INFO: renamed from: c0 */
    public final long m14496c0() {
        return Primary90;
    }

    /* JADX INFO: renamed from: d */
    public final long m14497d() {
        return Error30;
    }

    /* JADX INFO: renamed from: d0 */
    public final long m14498d0() {
        return Primary95;
    }

    /* JADX INFO: renamed from: e */
    public final long m14499e() {
        return Error40;
    }

    /* JADX INFO: renamed from: e0 */
    public final long m14500e0() {
        return Primary99;
    }

    /* JADX INFO: renamed from: f */
    public final long m14501f() {
        return Error80;
    }

    /* JADX INFO: renamed from: f0 */
    public final long m14502f0() {
        return Secondary0;
    }

    /* JADX INFO: renamed from: g */
    public final long m14503g() {
        return Error90;
    }

    /* JADX INFO: renamed from: g0 */
    public final long m14504g0() {
        return Secondary10;
    }

    /* JADX INFO: renamed from: h */
    public final long m14505h() {
        return Neutral0;
    }

    /* JADX INFO: renamed from: h0 */
    public final long m14506h0() {
        return Secondary100;
    }

    /* JADX INFO: renamed from: i */
    public final long m14507i() {
        return Neutral10;
    }

    /* JADX INFO: renamed from: i0 */
    public final long m14508i0() {
        return Secondary20;
    }

    /* JADX INFO: renamed from: j */
    public final long m14509j() {
        return Neutral100;
    }

    /* JADX INFO: renamed from: j0 */
    public final long m14510j0() {
        return Secondary30;
    }

    /* JADX INFO: renamed from: k */
    public final long m14511k() {
        return Neutral12;
    }

    /* JADX INFO: renamed from: k0 */
    public final long m14512k0() {
        return Secondary40;
    }

    /* JADX INFO: renamed from: l */
    public final long m14513l() {
        return Neutral17;
    }

    /* JADX INFO: renamed from: l0 */
    public final long m14514l0() {
        return Secondary50;
    }

    /* JADX INFO: renamed from: m */
    public final long m14515m() {
        return Neutral20;
    }

    /* JADX INFO: renamed from: m0 */
    public final long m14516m0() {
        return Secondary60;
    }

    /* JADX INFO: renamed from: n */
    public final long m14517n() {
        return Neutral22;
    }

    /* JADX INFO: renamed from: n0 */
    public final long m14518n0() {
        return Secondary70;
    }

    /* JADX INFO: renamed from: o */
    public final long m14519o() {
        return Neutral24;
    }

    /* JADX INFO: renamed from: o0 */
    public final long m14520o0() {
        return Secondary80;
    }

    /* JADX INFO: renamed from: p */
    public final long m14521p() {
        return Neutral30;
    }

    /* JADX INFO: renamed from: p0 */
    public final long m14522p0() {
        return Secondary90;
    }

    /* JADX INFO: renamed from: q */
    public final long m14523q() {
        return Neutral4;
    }

    /* JADX INFO: renamed from: q0 */
    public final long m14524q0() {
        return Secondary95;
    }

    /* JADX INFO: renamed from: r */
    public final long m14525r() {
        return Neutral40;
    }

    /* JADX INFO: renamed from: r0 */
    public final long m14526r0() {
        return Secondary99;
    }

    /* JADX INFO: renamed from: s */
    public final long m14527s() {
        return Neutral50;
    }

    /* JADX INFO: renamed from: s0 */
    public final long m14528s0() {
        return Tertiary0;
    }

    /* JADX INFO: renamed from: t */
    public final long m14529t() {
        return Neutral6;
    }

    /* JADX INFO: renamed from: t0 */
    public final long m14530t0() {
        return Tertiary10;
    }

    /* JADX INFO: renamed from: u */
    public final long m14531u() {
        return Neutral60;
    }

    /* JADX INFO: renamed from: u0 */
    public final long m14532u0() {
        return Tertiary100;
    }

    /* JADX INFO: renamed from: v */
    public final long m14533v() {
        return Neutral70;
    }

    /* JADX INFO: renamed from: v0 */
    public final long m14534v0() {
        return Tertiary20;
    }

    /* JADX INFO: renamed from: w */
    public final long m14535w() {
        return Neutral80;
    }

    /* JADX INFO: renamed from: w0 */
    public final long m14536w0() {
        return Tertiary30;
    }

    /* JADX INFO: renamed from: x */
    public final long m14537x() {
        return Neutral87;
    }

    /* JADX INFO: renamed from: x0 */
    public final long m14538x0() {
        return Tertiary40;
    }

    /* JADX INFO: renamed from: y */
    public final long m14539y() {
        return Neutral90;
    }

    /* JADX INFO: renamed from: y0 */
    public final long m14540y0() {
        return Tertiary50;
    }

    /* JADX INFO: renamed from: z */
    public final long m14541z() {
        return Neutral92;
    }

    /* JADX INFO: renamed from: z0 */
    public final long m14542z0() {
        return Tertiary60;
    }
}
