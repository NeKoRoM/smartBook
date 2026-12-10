package com.yandex.div2;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.data.Hashable;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.ListValidator;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelper;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.internal.parser.ValueValidator;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import io.appmetrica.analytics.impl.C23480G2;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\bW\b\u0016\u0018\u0000 £\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\b¤\u0001¥\u0001¦\u0001§\u0001Bã\u0004\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\r\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%\u0012\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u0012\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\r\u0012\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006\u0012\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0006\u0012\b\b\u0002\u00100\u001a\u00020%\u0012\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00106\u001a\u00020%\u0012\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\r\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010=\u0012\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\r\u0012\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\r\u0012\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\r\u0012\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u0006\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H\u0012\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\r\u0012\b\b\u0002\u0010K\u001a\u00020\u001d¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020.H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020.H\u0016¢\u0006\u0004\bP\u0010OJ\u000f\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bR\u0010SJë\u0004\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00062\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\r2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00062\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00062\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\r2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00062\b\b\u0002\u00100\u001a\u00020%2\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\b\b\u0002\u00106\u001a\u00020%2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\r2\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010=2\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\r2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\r2\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\r2\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00062\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H2\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\r2\b\b\u0002\u0010K\u001a\u00020\u001dH\u0016¢\u0006\u0004\bT\u0010UR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010[\u001a\u0004\b^\u0010]R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010[\u001a\u0004\bV\u0010]R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bZ\u0010bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010[\u001a\u0004\bc\u0010]R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bh\u0010a\u001a\u0004\bi\u0010bR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010[R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010a\u001a\u0004\bl\u0010bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010[R\u001a\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010aR\u001c\u0010$\u001a\u0004\u0018\u00010#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001c\u0010&\u001a\u0004\u0018\u00010%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010}\u001a\u0004\bh\u0010~R\u001c\u0010'\u001a\u0004\u0018\u00010%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010}\u001a\u0004\b\u007f\u0010~R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010[R\"\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010[\u001a\u0004\bk\u0010]R\"\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010[\u001a\u0004\bj\u0010]R#\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b\u007f\u0010a\u001a\u0005\b\u0080\u0001\u0010bR\u001b\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010[R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010[R\u0015\u00100\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u001b\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010[R\u0017\u00103\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\be\u0010\u0083\u0001R\u0018\u00105\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0015\u00106\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010}R#\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0087\u0001\u0010a\u001a\u0004\bp\u0010bR\u001f\u0010:\u001a\u0004\u0018\u0001098\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0005\b_\u0010\u008a\u0001R\u001f\u0010<\u001a\u0004\u0018\u00010;8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0005\bu\u0010\u008d\u0001R \u0010>\u001a\u0004\u0018\u00010=8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0082\u0001\u0010\u0090\u0001R\u001f\u0010?\u001a\u0004\u0018\u00010=8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010\u008f\u0001\u001a\u0005\bq\u0010\u0090\u0001R#\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0092\u0001\u0010a\u001a\u0004\by\u0010bR$\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010a\u001a\u0005\b\u0094\u0001\u0010bR#\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0095\u0001\u0010a\u001a\u0004\bg\u0010bR\"\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00068\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010[\u001a\u0005\b\u0097\u0001\u0010]R \u0010I\u001a\u0004\u0018\u00010H8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u0081\u0001\u0010\u009a\u0001R#\u0010J\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u009b\u0001\u0010a\u001a\u0004\b`\u0010bR\u001c\u0010K\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010r\u001a\u0005\b\u009d\u0001\u0010tR\u001b\u0010 \u0001\u001a\u0004\u0018\u00010.8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010.8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u009f\u0001¨\u0006¨\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivTabs;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "alignmentVertical", "", "alpha", "", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivBorder;", "border", "", "columnSpan", "Lcom/yandex/div2/DivDisappearAction;", "disappearActions", "", "dynamicHeight", "Lcom/yandex/div2/DivExtension;", "extensions", "Lcom/yandex/div2/DivFocus;", "focus", "hasSeparator", "Lcom/yandex/div2/DivSize;", "height", "", "id", "Lcom/yandex/div2/DivTabs$Item;", "items", "Lcom/yandex/div2/DivLayoutProvider;", "layoutProvider", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "paddings", "restrictParentScroll", "reuseId", "rowSpan", "Lcom/yandex/div2/DivAction;", "selectedActions", "selectedTab", "", "separatorColor", "separatorPaddings", "switchTabsByContentSwipeEnabled", "Lcom/yandex/div2/DivTabs$TabTitleDelimiter;", "tabTitleDelimiter", "Lcom/yandex/div2/DivTabs$TabTitleStyle;", "tabTitleStyle", "titlePaddings", "Lcom/yandex/div2/DivTooltip;", "tooltips", "Lcom/yandex/div2/DivTransform;", "transform", "Lcom/yandex/div2/DivChangeTransition;", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransition;", "transitionIn", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", "Lcom/yandex/div2/DivTrigger;", "variableTriggers", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div2/DivVisibility;", "visibility", "Lcom/yandex/div2/DivVisibilityAction;", "visibilityAction", "visibilityActions", "width", "<init>", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivSize;Ljava/lang/String;Ljava/util/List;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivTabs$TabTitleDelimiter;Lcom/yandex/div2/DivTabs$TabTitleStyle;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)V", "l0", "()I", "c", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "i0", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivSize;Ljava/lang/String;Ljava/util/List;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivTabs$TabTitleDelimiter;Lcom/yandex/div2/DivTabs$TabTitleStyle;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivTabs;", "a", "Lcom/yandex/div2/DivAccessibility;", "t", "()Lcom/yandex/div2/DivAccessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/json/expressions/Expression;", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "Lcom/yandex/div2/DivBorder;", "A", "()Lcom/yandex/div2/DivBorder;", "g", "h", "o", "i", "j", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div2/DivFocus;", "s", "()Lcom/yandex/div2/DivFocus;", "l", "m", "Lcom/yandex/div2/DivSize;", "getHeight", "()Lcom/yandex/div2/DivSize;", C13832nb.f102296q, "Ljava/lang/String;", "getId", "()Ljava/lang/String;", TtmlNode.TAG_P, "Lcom/yandex/div2/DivLayoutProvider;", "x", "()Lcom/yandex/div2/DivLayoutProvider;", "Lcom/yandex/div2/DivEdgeInsets;", "()Lcom/yandex/div2/DivEdgeInsets;", "v", "w", "y", "z", "Lcom/yandex/div2/DivTabs$TabTitleDelimiter;", "B", "Lcom/yandex/div2/DivTabs$TabTitleStyle;", "C", "D", "E", "Lcom/yandex/div2/DivTransform;", "()Lcom/yandex/div2/DivTransform;", "F", "Lcom/yandex/div2/DivChangeTransition;", "()Lcom/yandex/div2/DivChangeTransition;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/yandex/div2/DivAppearanceTransition;", "()Lcom/yandex/div2/DivAppearanceTransition;", "H", "I", "J", "k0", "K", "L", "getVisibility", "M", "Lcom/yandex/div2/DivVisibilityAction;", "()Lcom/yandex/div2/DivVisibilityAction;", "N", "O", "getWidth", "P", "Ljava/lang/Integer;", "_propertiesHash", "Q", "_hash", "R", "Companion", "Item", "TabTitleDelimiter", "TabTitleStyle", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivTabs implements JSONSerializable, Hashable, DivBase {

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: S */
    private static final Expression f142616S;

    /* JADX INFO: renamed from: T */
    private static final Expression f142617T;

    /* JADX INFO: renamed from: U */
    private static final Expression f142618U;

    /* JADX INFO: renamed from: V */
    private static final DivSize.WrapContent f142619V;

    /* JADX INFO: renamed from: W */
    private static final Expression f142620W;

    /* JADX INFO: renamed from: X */
    private static final Expression f142621X;

    /* JADX INFO: renamed from: Y */
    private static final Expression f142622Y;

    /* JADX INFO: renamed from: Z */
    private static final DivEdgeInsets f142623Z;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f142624a0;

    /* JADX INFO: renamed from: b0 */
    private static final DivEdgeInsets f142625b0;

    /* JADX INFO: renamed from: c0 */
    private static final Expression f142626c0;

    /* JADX INFO: renamed from: d0 */
    private static final DivSize.MatchParent f142627d0;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f142628e0;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f142629f0;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f142630g0;

    /* JADX INFO: renamed from: h0 */
    private static final ValueValidator f142631h0;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f142632i0;

    /* JADX INFO: renamed from: j0 */
    private static final ListValidator f142633j0;

    /* JADX INFO: renamed from: k0 */
    private static final ValueValidator f142634k0;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f142635l0;

    /* JADX INFO: renamed from: m0 */
    private static final ListValidator f142636m0;

    /* JADX INFO: renamed from: n0 */
    private static final Function2 f142637n0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final TabTitleDelimiter tabTitleDelimiter;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final TabTitleStyle tabTitleStyle;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final DivEdgeInsets titlePaddings;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final List tooltips;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final DivTransform transform;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final DivChangeTransition transitionChange;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionIn;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionOut;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final List transitionTriggers;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final List variableTriggers;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final List variables;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final Expression visibility;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final DivVisibilityAction visibilityAction;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final List visibilityActions;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final DivSize width;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private Integer _propertiesHash;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivAccessibility accessibility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Expression alignmentHorizontal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Expression alignmentVertical;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Expression alpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List background;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DivBorder border;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Expression columnSpan;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final List disappearActions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Expression dynamicHeight;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List extensions;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final DivFocus focus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Expression hasSeparator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final DivSize height;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final List items;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DivLayoutProvider layoutProvider;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DivEdgeInsets margins;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final DivEdgeInsets paddings;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Expression restrictParentScroll;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Expression reuseId;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Expression rowSpan;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final List selectedActions;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Expression selectedTab;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Expression separatorColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final DivEdgeInsets separatorPaddings;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Expression switchTabsByContentSwipeEnabled;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u000eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u000eR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u000eR\u0014\u0010(\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001dR\u0014\u0010,\u001a\u00020+8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002040.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101R\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u000eR\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivTabs;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTabs;", "Lcom/yandex/div/json/expressions/Expression;", "", "ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "COLUMN_SPAN_VALIDATOR", "", "DYNAMIC_HEIGHT_DEFAULT_VALUE", "HAS_SEPARATOR_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div2/DivTabs$Item;", "ITEMS_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "RESTRICT_PARENT_SCROLL_DEFAULT_VALUE", "ROW_SPAN_VALIDATOR", "SELECTED_TAB_DEFAULT_VALUE", "SELECTED_TAB_VALIDATOR", "", "SEPARATOR_COLOR_DEFAULT_VALUE", "Lcom/yandex/div2/DivEdgeInsets;", "SEPARATOR_PADDINGS_DEFAULT_VALUE", "Lcom/yandex/div2/DivEdgeInsets;", "SWITCH_TABS_BY_CONTENT_SWIPE_ENABLED_DEFAULT_VALUE", "TITLE_PADDINGS_DEFAULT_VALUE", "Lcom/yandex/div2/DivTransitionTrigger;", "TRANSITION_TRIGGERS_VALIDATOR", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "TYPE_HELPER_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentVertical;", "TYPE_HELPER_ALIGNMENT_VERTICAL", "Lcom/yandex/div2/DivVisibility;", "TYPE_HELPER_VISIBILITY", "VISIBILITY_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "WIDTH_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivTabs m128581a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivAccessibility divAccessibility = (DivAccessibility) JsonParser.m123345C(json, "accessibility", DivAccessibility.INSTANCE.m124609b(), logger, env);
            Expression expressionM123355M = JsonParser.m123355M(json, "alignment_horizontal", DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, DivTabs.f142628e0);
            Expression expressionM123355M2 = JsonParser.m123355M(json, "alignment_vertical", DivAlignmentVertical.INSTANCE.m124794a(), logger, env, DivTabs.f142629f0);
            Expression expressionM123354L = JsonParser.m123354L(json, "alpha", ParsingConvertersKt.m123465c(), DivTabs.f142631h0, logger, env, DivTabs.f142616S, TypeHelpersKt.f135654d);
            if (expressionM123354L == null) {
                expressionM123354L = DivTabs.f142616S;
            }
            Expression expression = expressionM123354L;
            List listM123362T = JsonParser.m123362T(json, C23480G2.f163257g, DivBackground.INSTANCE.m124916b(), logger, env);
            DivBorder divBorder = (DivBorder) JsonParser.m123345C(json, "border", DivBorder.INSTANCE.m124987b(), logger, env);
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivTabs.f142632i0;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Expression expressionM123353K = JsonParser.m123353K(json, "column_span", function1M123466d, valueValidator, logger, env, typeHelper);
            List listM123362T2 = JsonParser.m123362T(json, "disappear_actions", DivDisappearAction.INSTANCE.m125563b(), logger, env);
            Function1 function1M123463a = ParsingConvertersKt.m123463a();
            Expression expression2 = DivTabs.f142617T;
            TypeHelper typeHelper2 = TypeHelpersKt.f135651a;
            Expression expressionM123356N = JsonParser.m123356N(json, "dynamic_height", function1M123463a, logger, env, expression2, typeHelper2);
            if (expressionM123356N == null) {
                expressionM123356N = DivTabs.f142617T;
            }
            Expression expression3 = expressionM123356N;
            List listM123362T3 = JsonParser.m123362T(json, "extensions", DivExtension.INSTANCE.m125703b(), logger, env);
            DivFocus divFocus = (DivFocus) JsonParser.m123345C(json, "focus", DivFocus.INSTANCE.m125877b(), logger, env);
            Expression expressionM123356N2 = JsonParser.m123356N(json, "has_separator", ParsingConvertersKt.m123463a(), logger, env, DivTabs.f142618U, typeHelper2);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivTabs.f142618U;
            }
            Expression expression4 = expressionM123356N2;
            DivSize.Companion companion = DivSize.INSTANCE;
            DivSize divSize = (DivSize) JsonParser.m123345C(json, "height", companion.m128100b(), logger, env);
            if (divSize == null) {
                divSize = DivTabs.f142619V;
            }
            DivSize divSize2 = divSize;
            Intrinsics.m151743i(divSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
            String str = (String) JsonParser.m123347E(json, "id", logger, env);
            List listM123344B = JsonParser.m123344B(json, "items", Item.INSTANCE.m128590b(), DivTabs.f142633j0, logger, env);
            Intrinsics.m151743i(listM123344B, "readList(json, \"items\", …S_VALIDATOR, logger, env)");
            DivLayoutProvider divLayoutProvider = (DivLayoutProvider) JsonParser.m123345C(json, "layout_provider", DivLayoutProvider.INSTANCE.m127068b(), logger, env);
            DivEdgeInsets.Companion companion2 = DivEdgeInsets.INSTANCE;
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", companion2.m125648b(), logger, env);
            DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", companion2.m125648b(), logger, env);
            Expression expressionM123356N3 = JsonParser.m123356N(json, "restrict_parent_scroll", ParsingConvertersKt.m123463a(), logger, env, DivTabs.f142620W, typeHelper2);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivTabs.f142620W;
            }
            Expression expression5 = expressionM123356N3;
            Expression expressionM123352J = JsonParser.m123352J(json, "reuse_id", logger, env, TypeHelpersKt.f135653c);
            Expression expressionM123353K2 = JsonParser.m123353K(json, "row_span", ParsingConvertersKt.m123466d(), DivTabs.f142634k0, logger, env, typeHelper);
            List listM123362T4 = JsonParser.m123362T(json, "selected_actions", DivAction.INSTANCE.m124647b(), logger, env);
            Expression expressionM123354L2 = JsonParser.m123354L(json, "selected_tab", ParsingConvertersKt.m123466d(), DivTabs.f142635l0, logger, env, DivTabs.f142621X, typeHelper);
            if (expressionM123354L2 == null) {
                expressionM123354L2 = DivTabs.f142621X;
            }
            Expression expression6 = expressionM123354L2;
            Expression expressionM123356N4 = JsonParser.m123356N(json, "separator_color", ParsingConvertersKt.m123467e(), logger, env, DivTabs.f142622Y, TypeHelpersKt.f135656f);
            if (expressionM123356N4 == null) {
                expressionM123356N4 = DivTabs.f142622Y;
            }
            Expression expression7 = expressionM123356N4;
            DivEdgeInsets divEdgeInsets3 = (DivEdgeInsets) JsonParser.m123345C(json, "separator_paddings", companion2.m125648b(), logger, env);
            if (divEdgeInsets3 == null) {
                divEdgeInsets3 = DivTabs.f142623Z;
            }
            DivEdgeInsets divEdgeInsets4 = divEdgeInsets3;
            Intrinsics.m151743i(divEdgeInsets4, "JsonParser.readOptional(…OR_PADDINGS_DEFAULT_VALUE");
            Expression expressionM123356N5 = JsonParser.m123356N(json, "switch_tabs_by_content_swipe_enabled", ParsingConvertersKt.m123463a(), logger, env, DivTabs.f142624a0, typeHelper2);
            if (expressionM123356N5 == null) {
                expressionM123356N5 = DivTabs.f142624a0;
            }
            Expression expression8 = expressionM123356N5;
            TabTitleDelimiter tabTitleDelimiter = (TabTitleDelimiter) JsonParser.m123345C(json, "tab_title_delimiter", TabTitleDelimiter.INSTANCE.m128596b(), logger, env);
            TabTitleStyle tabTitleStyle = (TabTitleStyle) JsonParser.m123345C(json, "tab_title_style", TabTitleStyle.INSTANCE.m128637b(), logger, env);
            DivEdgeInsets divEdgeInsets5 = (DivEdgeInsets) JsonParser.m123345C(json, "title_paddings", companion2.m125648b(), logger, env);
            if (divEdgeInsets5 == null) {
                divEdgeInsets5 = DivTabs.f142625b0;
            }
            DivEdgeInsets divEdgeInsets6 = divEdgeInsets5;
            Intrinsics.m151743i(divEdgeInsets6, "JsonParser.readOptional(…LE_PADDINGS_DEFAULT_VALUE");
            List listM123362T5 = JsonParser.m123362T(json, "tooltips", DivTooltip.INSTANCE.m129346b(), logger, env);
            DivTransform divTransform = (DivTransform) JsonParser.m123345C(json, "transform", DivTransform.INSTANCE.m129380b(), logger, env);
            DivChangeTransition divChangeTransition = (DivChangeTransition) JsonParser.m123345C(json, "transition_change", DivChangeTransition.INSTANCE.m125061b(), logger, env);
            DivAppearanceTransition.Companion companion3 = DivAppearanceTransition.INSTANCE;
            DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_in", companion3.m124879b(), logger, env);
            DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_out", companion3.m124879b(), logger, env);
            List listM123359Q = JsonParser.m123359Q(json, "transition_triggers", DivTransitionTrigger.INSTANCE.m129400a(), DivTabs.f142636m0, logger, env);
            List listM123362T6 = JsonParser.m123362T(json, "variable_triggers", DivTrigger.INSTANCE.m129410b(), logger, env);
            List listM123362T7 = JsonParser.m123362T(json, "variables", DivVariable.INSTANCE.m129469b(), logger, env);
            Expression expressionM123356N6 = JsonParser.m123356N(json, "visibility", DivVisibility.INSTANCE.m129679a(), logger, env, DivTabs.f142626c0, DivTabs.f142630g0);
            if (expressionM123356N6 == null) {
                expressionM123356N6 = DivTabs.f142626c0;
            }
            Expression expression9 = expressionM123356N6;
            DivVisibilityAction.Companion companion4 = DivVisibilityAction.INSTANCE;
            DivVisibilityAction divVisibilityAction = (DivVisibilityAction) JsonParser.m123345C(json, "visibility_action", companion4.m129697b(), logger, env);
            List listM123362T8 = JsonParser.m123362T(json, "visibility_actions", companion4.m129697b(), logger, env);
            DivSize divSize3 = (DivSize) JsonParser.m123345C(json, "width", companion.m128100b(), logger, env);
            if (divSize3 == null) {
                divSize3 = DivTabs.f142627d0;
            }
            Intrinsics.m151743i(divSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
            return new DivTabs(divAccessibility, expressionM123355M, expressionM123355M2, expression, listM123362T, divBorder, expressionM123353K, listM123362T2, expression3, listM123362T3, divFocus, expression4, divSize2, str, listM123344B, divLayoutProvider, divEdgeInsets, divEdgeInsets2, expression5, expressionM123352J, expressionM123353K2, listM123362T4, expression6, expression7, divEdgeInsets4, expression8, tabTitleDelimiter, tabTitleStyle, divEdgeInsets6, listM123362T5, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123359Q, listM123362T6, listM123362T7, expression9, divVisibilityAction, listM123362T8, divSize3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001cB+\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$Item;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/Expression;", "", "title", "Lcom/yandex/div2/DivAction;", "titleClickAction", "<init>", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAction;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAction;)Lcom/yandex/div2/DivTabs$Item;", "a", "Lcom/yandex/div2/Div;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Integer;", "_hash", "e", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class Item implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: f */
        private static final Function2 f142686f = new Function2<ParsingEnvironment, JSONObject, Item>() { // from class: com.yandex.div2.DivTabs$Item$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTabs.Item invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivTabs.Item.INSTANCE.m128589a(env, it);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Div div;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Expression title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final DivAction titleClickAction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$Item$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivTabs$Item;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTabs$Item;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Item m128589a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                Object objM123381s = JsonParser.m123381s(json, TtmlNode.TAG_DIV, Div.INSTANCE.m124533b(), logger, env);
                Intrinsics.m151743i(objM123381s, "read(json, \"div\", Div.CREATOR, logger, env)");
                Expression expressionM123383u = JsonParser.m123383u(json, "title", logger, env, TypeHelpersKt.f135653c);
                Intrinsics.m151743i(expressionM123383u, "readExpression(json, \"ti… env, TYPE_HELPER_STRING)");
                return new Item((Div) objM123381s, expressionM123383u, (DivAction) JsonParser.m123345C(json, "title_click_action", DivAction.INSTANCE.m124647b(), logger, env));
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m128590b() {
                return Item.f142686f;
            }
        }

        public Item(Div div, Expression title, DivAction divAction) {
            Intrinsics.m151744j(div, "div");
            Intrinsics.m151744j(title, "title");
            this.div = div;
            this.title = title;
            this.titleClickAction = divAction;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ Item m128587d(Item item, Div div, Expression expression, DivAction divAction, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
            }
            if ((i3 & 1) != 0) {
                div = item.div;
            }
            if ((i3 & 2) != 0) {
                expression = item.title;
            }
            if ((i3 & 4) != 0) {
                divAction = item.titleClickAction;
            }
            return item.m128588b(div, expression, divAction);
        }

        /* JADX INFO: renamed from: b */
        public Item m128588b(Div div, Expression title, DivAction titleClickAction) {
            Intrinsics.m151744j(div, "div");
            Intrinsics.m151744j(title, "title");
            return new Item(div, title, titleClickAction);
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.div.mo122799c() + this.title.hashCode();
            DivAction divAction = this.titleClickAction;
            int iMo122799c = iHashCode + (divAction != null ? divAction.mo122799c() : 0);
            this._hash = Integer.valueOf(iMo122799c);
            return iMo122799c;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            Div div = this.div;
            if (div != null) {
                jSONObject.put(TtmlNode.TAG_DIV, div.mo124139u());
            }
            JsonParserKt.m123402i(jSONObject, "title", this.title);
            DivAction divAction = this.titleClickAction;
            if (divAction != null) {
                jSONObject.put("title_click_action", divAction.mo124139u());
            }
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0019B+\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$TabTitleDelimiter;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivFixedSize;", "height", "Lcom/yandex/div/json/expressions/Expression;", "Landroid/net/Uri;", "imageUrl", "width", "<init>", "(Lcom/yandex/div2/DivFixedSize;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivFixedSize;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div2/DivFixedSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Integer;", "_hash", "e", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class TabTitleDelimiter implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: f */
        private static final DivFixedSize f142693f;

        /* JADX INFO: renamed from: g */
        private static final DivFixedSize f142694g;

        /* JADX INFO: renamed from: h */
        private static final Function2 f142695h;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DivFixedSize height;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Expression imageUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final DivFixedSize width;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$TabTitleDelimiter$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivTabs$TabTitleDelimiter;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTabs$TabTitleDelimiter;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivFixedSize;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivFixedSize;", "WIDTH_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final TabTitleDelimiter m128595a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                DivFixedSize.Companion companion = DivFixedSize.INSTANCE;
                DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, "height", companion.m125855b(), logger, env);
                if (divFixedSize == null) {
                    divFixedSize = TabTitleDelimiter.f142693f;
                }
                DivFixedSize divFixedSize2 = divFixedSize;
                Intrinsics.m151743i(divFixedSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
                Expression expressionM123385w = JsonParser.m123385w(json, CampaignEx.JSON_KEY_IMAGE_URL, ParsingConvertersKt.m123468f(), logger, env, TypeHelpersKt.f135655e);
                Intrinsics.m151743i(expressionM123385w, "readExpression(json, \"im…er, env, TYPE_HELPER_URI)");
                DivFixedSize divFixedSize3 = (DivFixedSize) JsonParser.m123345C(json, "width", companion.m125855b(), logger, env);
                if (divFixedSize3 == null) {
                    divFixedSize3 = TabTitleDelimiter.f142694g;
                }
                Intrinsics.m151743i(divFixedSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
                return new TabTitleDelimiter(divFixedSize2, expressionM123385w, divFixedSize3);
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m128596b() {
                return TabTitleDelimiter.f142695h;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            Expression.Companion companion = Expression.INSTANCE;
            int i3 = 1;
            f142693f = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(12L), i3, null == true ? 1 : 0);
            f142694g = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(12L), i3, null == true ? 1 : 0);
            f142695h = new Function2<ParsingEnvironment, JSONObject, TabTitleDelimiter>() { // from class: com.yandex.div2.DivTabs$TabTitleDelimiter$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTabs.TabTitleDelimiter invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return DivTabs.TabTitleDelimiter.INSTANCE.m128595a(env, it);
                }
            };
        }

        public TabTitleDelimiter(DivFixedSize height, Expression imageUrl, DivFixedSize width) {
            Intrinsics.m151744j(height, "height");
            Intrinsics.m151744j(imageUrl, "imageUrl");
            Intrinsics.m151744j(width, "width");
            this.height = height;
            this.imageUrl = imageUrl;
            this.width = width;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.height.mo122799c() + this.imageUrl.hashCode() + this.width.mo122799c();
            this._hash = Integer.valueOf(iHashCode);
            return iHashCode;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            DivFixedSize divFixedSize = this.height;
            if (divFixedSize != null) {
                jSONObject.put("height", divFixedSize.mo124139u());
            }
            JsonParserKt.m123403j(jSONObject, CampaignEx.JSON_KEY_IMAGE_URL, this.imageUrl, ParsingConvertersKt.m123469g());
            DivFixedSize divFixedSize2 = this.width;
            if (divFixedSize2 != null) {
                jSONObject.put("width", divFixedSize2.mo124139u());
            }
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0016\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0002>?B«\u0002\b\u0007\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010'R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010'R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010'R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010'R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010'R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010'R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010'R\u001c\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010'R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010'R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010'R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010'R\u001c\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010'R\u0014\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u00048\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006@"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$TabTitleStyle;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", "activeBackgroundColor", "Lcom/yandex/div2/DivFontWeight;", "activeFontWeight", "activeTextColor", "", "animationDuration", "Lcom/yandex/div2/DivTabs$TabTitleStyle$AnimationType;", "animationType", "cornerRadius", "Lcom/yandex/div2/DivCornersRadius;", "cornersRadius", "", TtmlNode.ATTR_TTS_FONT_FAMILY, TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "fontSizeUnit", TtmlNode.ATTR_TTS_FONT_WEIGHT, "inactiveBackgroundColor", "inactiveFontWeight", "inactiveTextColor", "itemSpacing", "", "letterSpacing", "lineHeight", "Lcom/yandex/div2/DivEdgeInsets;", "paddings", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivCornersRadius;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "Lcom/yandex/div2/DivCornersRadius;", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "r", "Lcom/yandex/div2/DivEdgeInsets;", "s", "Ljava/lang/Integer;", "_hash", "t", "AnimationType", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class TabTitleStyle implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: A */
        private static final Expression f142701A;

        /* JADX INFO: renamed from: B */
        private static final Expression f142702B;

        /* JADX INFO: renamed from: C */
        private static final Expression f142703C;

        /* JADX INFO: renamed from: D */
        private static final Expression f142704D;

        /* JADX INFO: renamed from: E */
        private static final DivEdgeInsets f142705E;

        /* JADX INFO: renamed from: F */
        private static final TypeHelper f142706F;

        /* JADX INFO: renamed from: G */
        private static final TypeHelper f142707G;

        /* JADX INFO: renamed from: H */
        private static final TypeHelper f142708H;

        /* JADX INFO: renamed from: I */
        private static final TypeHelper f142709I;

        /* JADX INFO: renamed from: J */
        private static final TypeHelper f142710J;

        /* JADX INFO: renamed from: K */
        private static final ValueValidator f142711K;

        /* JADX INFO: renamed from: L */
        private static final ValueValidator f142712L;

        /* JADX INFO: renamed from: M */
        private static final ValueValidator f142713M;

        /* JADX INFO: renamed from: N */
        private static final ValueValidator f142714N;

        /* JADX INFO: renamed from: O */
        private static final ValueValidator f142715O;

        /* JADX INFO: renamed from: P */
        private static final Function2 f142716P;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: u */
        private static final Expression f142718u;

        /* JADX INFO: renamed from: v */
        private static final Expression f142719v;

        /* JADX INFO: renamed from: w */
        private static final Expression f142720w;

        /* JADX INFO: renamed from: x */
        private static final Expression f142721x;

        /* JADX INFO: renamed from: y */
        private static final Expression f142722y;

        /* JADX INFO: renamed from: z */
        private static final Expression f142723z;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Expression activeBackgroundColor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Expression activeFontWeight;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Expression activeTextColor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Expression animationDuration;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Expression animationType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Expression cornerRadius;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DivCornersRadius cornersRadius;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Expression fontFamily;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Expression fontSize;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Expression fontSizeUnit;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Expression fontWeight;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final Expression inactiveBackgroundColor;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Expression inactiveFontWeight;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final Expression inactiveTextColor;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Expression itemSpacing;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final Expression letterSpacing;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final Expression lineHeight;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final DivEdgeInsets paddings;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$TabTitleStyle$AnimationType;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Converter", "f", "g", "h", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public enum AnimationType {
            SLIDE("slide"),
            FADE("fade"),
            NONE("none");


            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: d */
            private static final Function1 f142744d = new Function1<String, AnimationType>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$AnimationType$Converter$FROM_STRING$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTabs.TabTitleStyle.AnimationType invoke(String string) {
                    Intrinsics.m151744j(string, "string");
                    DivTabs.TabTitleStyle.AnimationType animationType = DivTabs.TabTitleStyle.AnimationType.SLIDE;
                    if (Intrinsics.m151739e(string, animationType.value)) {
                        return animationType;
                    }
                    DivTabs.TabTitleStyle.AnimationType animationType2 = DivTabs.TabTitleStyle.AnimationType.FADE;
                    if (Intrinsics.m151739e(string, animationType2.value)) {
                        return animationType2;
                    }
                    DivTabs.TabTitleStyle.AnimationType animationType3 = DivTabs.TabTitleStyle.AnimationType.NONE;
                    if (Intrinsics.m151739e(string, animationType3.value)) {
                        return animationType3;
                    }
                    return null;
                }
            };

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String value;

            /* JADX INFO: renamed from: com.yandex.div2.DivTabs$TabTitleStyle$AnimationType$Converter, reason: from kotlin metadata */
            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$TabTitleStyle$AnimationType$Converter;", "", "<init>", "()V", "Lcom/yandex/div2/DivTabs$TabTitleStyle$AnimationType;", "obj", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivTabs$TabTitleStyle$AnimationType;)Ljava/lang/String;", "Lkotlin/Function1;", "FROM_STRING", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final Function1 m128633a() {
                    return AnimationType.f142744d;
                }

                /* JADX INFO: renamed from: b */
                public final String m128634b(AnimationType obj) {
                    Intrinsics.m151744j(obj, "obj");
                    return obj.value;
                }
            }

            AnimationType(String str) {
                this.value = str;
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0013R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0019R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0013R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0013R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0013R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0013R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0019R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020!0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020!0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020!0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.¨\u00063"}, m150671d2 = {"Lcom/yandex/div2/DivTabs$TabTitleStyle$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivTabs$TabTitleStyle;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTabs$TabTitleStyle;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "ACTIVE_BACKGROUND_COLOR_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "ACTIVE_TEXT_COLOR_DEFAULT_VALUE", "", "ANIMATION_DURATION_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/ValueValidator;", "ANIMATION_DURATION_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "Lcom/yandex/div2/DivTabs$TabTitleStyle$AnimationType;", "ANIMATION_TYPE_DEFAULT_VALUE", "CORNER_RADIUS_VALIDATOR", "FONT_SIZE_DEFAULT_VALUE", "Lcom/yandex/div2/DivSizeUnit;", "FONT_SIZE_UNIT_DEFAULT_VALUE", "FONT_SIZE_VALIDATOR", "Lcom/yandex/div2/DivFontWeight;", "FONT_WEIGHT_DEFAULT_VALUE", "INACTIVE_TEXT_COLOR_DEFAULT_VALUE", "ITEM_SPACING_DEFAULT_VALUE", "ITEM_SPACING_VALIDATOR", "", "LETTER_SPACING_DEFAULT_VALUE", "LINE_HEIGHT_VALIDATOR", "Lcom/yandex/div2/DivEdgeInsets;", "PADDINGS_DEFAULT_VALUE", "Lcom/yandex/div2/DivEdgeInsets;", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_ACTIVE_FONT_WEIGHT", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_ANIMATION_TYPE", "TYPE_HELPER_FONT_SIZE_UNIT", "TYPE_HELPER_FONT_WEIGHT", "TYPE_HELPER_INACTIVE_FONT_WEIGHT", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final TabTitleStyle m128636a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                Function1 function1M123467e = ParsingConvertersKt.m123467e();
                Expression expression = TabTitleStyle.f142718u;
                TypeHelper typeHelper = TypeHelpersKt.f135656f;
                Expression expressionM123356N = JsonParser.m123356N(json, "active_background_color", function1M123467e, logger, env, expression, typeHelper);
                if (expressionM123356N == null) {
                    expressionM123356N = TabTitleStyle.f142718u;
                }
                Expression expression2 = expressionM123356N;
                DivFontWeight.Companion companion = DivFontWeight.INSTANCE;
                Expression expressionM123355M = JsonParser.m123355M(json, "active_font_weight", companion.m125904a(), logger, env, TabTitleStyle.f142706F);
                Expression expressionM123356N2 = JsonParser.m123356N(json, "active_text_color", ParsingConvertersKt.m123467e(), logger, env, TabTitleStyle.f142719v, typeHelper);
                if (expressionM123356N2 == null) {
                    expressionM123356N2 = TabTitleStyle.f142719v;
                }
                Expression expression3 = expressionM123356N2;
                Function1 function1M123466d = ParsingConvertersKt.m123466d();
                ValueValidator valueValidator = TabTitleStyle.f142711K;
                Expression expression4 = TabTitleStyle.f142720w;
                TypeHelper typeHelper2 = TypeHelpersKt.f135652b;
                Expression expressionM123354L = JsonParser.m123354L(json, "animation_duration", function1M123466d, valueValidator, logger, env, expression4, typeHelper2);
                if (expressionM123354L == null) {
                    expressionM123354L = TabTitleStyle.f142720w;
                }
                Expression expression5 = expressionM123354L;
                Expression expressionM123356N3 = JsonParser.m123356N(json, "animation_type", AnimationType.INSTANCE.m128633a(), logger, env, TabTitleStyle.f142721x, TabTitleStyle.f142707G);
                if (expressionM123356N3 == null) {
                    expressionM123356N3 = TabTitleStyle.f142721x;
                }
                Expression expression6 = expressionM123356N3;
                Expression expressionM123353K = JsonParser.m123353K(json, "corner_radius", ParsingConvertersKt.m123466d(), TabTitleStyle.f142712L, logger, env, typeHelper2);
                DivCornersRadius divCornersRadius = (DivCornersRadius) JsonParser.m123345C(json, "corners_radius", DivCornersRadius.INSTANCE.m125325b(), logger, env);
                Expression expressionM123352J = JsonParser.m123352J(json, "font_family", logger, env, TypeHelpersKt.f135653c);
                Expression expressionM123354L2 = JsonParser.m123354L(json, "font_size", ParsingConvertersKt.m123466d(), TabTitleStyle.f142713M, logger, env, TabTitleStyle.f142722y, typeHelper2);
                if (expressionM123354L2 == null) {
                    expressionM123354L2 = TabTitleStyle.f142722y;
                }
                Expression expression7 = expressionM123354L2;
                Expression expressionM123356N4 = JsonParser.m123356N(json, "font_size_unit", DivSizeUnit.INSTANCE.m128119a(), logger, env, TabTitleStyle.f142723z, TabTitleStyle.f142708H);
                if (expressionM123356N4 == null) {
                    expressionM123356N4 = TabTitleStyle.f142723z;
                }
                Expression expression8 = expressionM123356N4;
                Expression expressionM123356N5 = JsonParser.m123356N(json, "font_weight", companion.m125904a(), logger, env, TabTitleStyle.f142701A, TabTitleStyle.f142709I);
                if (expressionM123356N5 == null) {
                    expressionM123356N5 = TabTitleStyle.f142701A;
                }
                Expression expression9 = expressionM123356N5;
                Expression expressionM123355M2 = JsonParser.m123355M(json, "inactive_background_color", ParsingConvertersKt.m123467e(), logger, env, typeHelper);
                Expression expressionM123355M3 = JsonParser.m123355M(json, "inactive_font_weight", companion.m125904a(), logger, env, TabTitleStyle.f142710J);
                Expression expressionM123356N6 = JsonParser.m123356N(json, "inactive_text_color", ParsingConvertersKt.m123467e(), logger, env, TabTitleStyle.f142702B, typeHelper);
                if (expressionM123356N6 == null) {
                    expressionM123356N6 = TabTitleStyle.f142702B;
                }
                Expression expression10 = expressionM123356N6;
                Expression expressionM123354L3 = JsonParser.m123354L(json, "item_spacing", ParsingConvertersKt.m123466d(), TabTitleStyle.f142714N, logger, env, TabTitleStyle.f142703C, typeHelper2);
                if (expressionM123354L3 == null) {
                    expressionM123354L3 = TabTitleStyle.f142703C;
                }
                Expression expression11 = expressionM123354L3;
                Expression expressionM123356N7 = JsonParser.m123356N(json, "letter_spacing", ParsingConvertersKt.m123465c(), logger, env, TabTitleStyle.f142704D, TypeHelpersKt.f135654d);
                if (expressionM123356N7 == null) {
                    expressionM123356N7 = TabTitleStyle.f142704D;
                }
                Expression expression12 = expressionM123356N7;
                Expression expressionM123353K2 = JsonParser.m123353K(json, "line_height", ParsingConvertersKt.m123466d(), TabTitleStyle.f142715O, logger, env, typeHelper2);
                DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", DivEdgeInsets.INSTANCE.m125648b(), logger, env);
                if (divEdgeInsets == null) {
                    divEdgeInsets = TabTitleStyle.f142705E;
                }
                Intrinsics.m151743i(divEdgeInsets, "JsonParser.readOptional(…?: PADDINGS_DEFAULT_VALUE");
                return new TabTitleStyle(expression2, expressionM123355M, expression3, expression5, expression6, expressionM123353K, divCornersRadius, expressionM123352J, expression7, expression8, expression9, expressionM123355M2, expressionM123355M3, expression10, expression11, expression12, expressionM123353K2, divEdgeInsets);
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m128637b() {
                return TabTitleStyle.f142716P;
            }
        }

        static {
            Expression.Companion companion = Expression.INSTANCE;
            f142718u = companion.m124188a(-9120);
            f142719v = companion.m124188a(-872415232);
            f142720w = companion.m124188a(300L);
            f142721x = companion.m124188a(AnimationType.SLIDE);
            f142722y = companion.m124188a(12L);
            f142723z = companion.m124188a(DivSizeUnit.SP);
            f142701A = companion.m124188a(DivFontWeight.REGULAR);
            f142702B = companion.m124188a(Integer.MIN_VALUE);
            f142703C = companion.m124188a(0L);
            f142704D = companion.m124188a(Double.valueOf(0.0d));
            f142705E = new DivEdgeInsets(companion.m124188a(6L), null, companion.m124188a(8L), companion.m124188a(8L), null, companion.m124188a(6L), null, 82, null);
            TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
            f142706F = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$Companion$TYPE_HELPER_ACTIVE_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f142707G = companion2.m123481a(ArraysKt.m150994p0(AnimationType.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$Companion$TYPE_HELPER_ANIMATION_TYPE$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivTabs.TabTitleStyle.AnimationType);
                }
            });
            f142708H = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivSizeUnit);
                }
            });
            f142709I = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$Companion$TYPE_HELPER_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f142710J = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$Companion$TYPE_HELPER_INACTIVE_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f142711K = new ValueValidator() { // from class: com.yandex.div2.se
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabs.TabTitleStyle.m128611g(((Long) obj).longValue());
                }
            };
            f142712L = new ValueValidator() { // from class: com.yandex.div2.te
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabs.TabTitleStyle.m128612h(((Long) obj).longValue());
                }
            };
            f142713M = new ValueValidator() { // from class: com.yandex.div2.ue
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabs.TabTitleStyle.m128613i(((Long) obj).longValue());
                }
            };
            f142714N = new ValueValidator() { // from class: com.yandex.div2.ve
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabs.TabTitleStyle.m128614j(((Long) obj).longValue());
                }
            };
            f142715O = new ValueValidator() { // from class: com.yandex.div2.we
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabs.TabTitleStyle.m128615k(((Long) obj).longValue());
                }
            };
            f142716P = new Function2<ParsingEnvironment, JSONObject, TabTitleStyle>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTabs.TabTitleStyle invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return DivTabs.TabTitleStyle.INSTANCE.m128636a(env, it);
                }
            };
        }

        public TabTitleStyle(Expression activeBackgroundColor, Expression expression, Expression activeTextColor, Expression animationDuration, Expression animationType, Expression expression2, DivCornersRadius divCornersRadius, Expression expression3, Expression fontSize, Expression fontSizeUnit, Expression fontWeight, Expression expression4, Expression expression5, Expression inactiveTextColor, Expression itemSpacing, Expression letterSpacing, Expression expression6, DivEdgeInsets paddings) {
            Intrinsics.m151744j(activeBackgroundColor, "activeBackgroundColor");
            Intrinsics.m151744j(activeTextColor, "activeTextColor");
            Intrinsics.m151744j(animationDuration, "animationDuration");
            Intrinsics.m151744j(animationType, "animationType");
            Intrinsics.m151744j(fontSize, "fontSize");
            Intrinsics.m151744j(fontSizeUnit, "fontSizeUnit");
            Intrinsics.m151744j(fontWeight, "fontWeight");
            Intrinsics.m151744j(inactiveTextColor, "inactiveTextColor");
            Intrinsics.m151744j(itemSpacing, "itemSpacing");
            Intrinsics.m151744j(letterSpacing, "letterSpacing");
            Intrinsics.m151744j(paddings, "paddings");
            this.activeBackgroundColor = activeBackgroundColor;
            this.activeFontWeight = expression;
            this.activeTextColor = activeTextColor;
            this.animationDuration = animationDuration;
            this.animationType = animationType;
            this.cornerRadius = expression2;
            this.cornersRadius = divCornersRadius;
            this.fontFamily = expression3;
            this.fontSize = fontSize;
            this.fontSizeUnit = fontSizeUnit;
            this.fontWeight = fontWeight;
            this.inactiveBackgroundColor = expression4;
            this.inactiveFontWeight = expression5;
            this.inactiveTextColor = inactiveTextColor;
            this.itemSpacing = itemSpacing;
            this.letterSpacing = letterSpacing;
            this.lineHeight = expression6;
            this.paddings = paddings;
        }

        public /* synthetic */ TabTitleStyle(Expression expression, Expression expression2, Expression expression3, Expression expression4, Expression expression5, Expression expression6, DivCornersRadius divCornersRadius, Expression expression7, Expression expression8, Expression expression9, Expression expression10, Expression expression11, Expression expression12, Expression expression13, Expression expression14, Expression expression15, Expression expression16, DivEdgeInsets divEdgeInsets, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? f142718u : expression, (i3 & 2) != 0 ? null : expression2, (i3 & 4) != 0 ? f142719v : expression3, (i3 & 8) != 0 ? f142720w : expression4, (i3 & 16) != 0 ? f142721x : expression5, (i3 & 32) != 0 ? null : expression6, (i3 & 64) != 0 ? null : divCornersRadius, (i3 & 128) != 0 ? null : expression7, (i3 & 256) != 0 ? f142722y : expression8, (i3 & 512) != 0 ? f142723z : expression9, (i3 & 1024) != 0 ? f142701A : expression10, (i3 & C13781a.f101803n) != 0 ? null : expression11, (i3 & 4096) != 0 ? null : expression12, (i3 & Segment.SIZE) != 0 ? f142702B : expression13, (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? f142703C : expression14, (i3 & 32768) != 0 ? f142704D : expression15, (i3 & 65536) != 0 ? null : expression16, (i3 & 131072) != 0 ? f142705E : divEdgeInsets);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final boolean m128611g(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final boolean m128612h(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final boolean m128613i(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final boolean m128614j(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final boolean m128615k(long j3) {
            return j3 >= 0;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.activeBackgroundColor.hashCode();
            Expression expression = this.activeFontWeight;
            int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0) + this.activeTextColor.hashCode() + this.animationDuration.hashCode() + this.animationType.hashCode();
            Expression expression2 = this.cornerRadius;
            int iHashCode3 = iHashCode2 + (expression2 != null ? expression2.hashCode() : 0);
            DivCornersRadius divCornersRadius = this.cornersRadius;
            int iMo122799c = iHashCode3 + (divCornersRadius != null ? divCornersRadius.mo122799c() : 0);
            Expression expression3 = this.fontFamily;
            int iHashCode4 = iMo122799c + (expression3 != null ? expression3.hashCode() : 0) + this.fontSize.hashCode() + this.fontSizeUnit.hashCode() + this.fontWeight.hashCode();
            Expression expression4 = this.inactiveBackgroundColor;
            int iHashCode5 = iHashCode4 + (expression4 != null ? expression4.hashCode() : 0);
            Expression expression5 = this.inactiveFontWeight;
            int iHashCode6 = iHashCode5 + (expression5 != null ? expression5.hashCode() : 0) + this.inactiveTextColor.hashCode() + this.itemSpacing.hashCode() + this.letterSpacing.hashCode();
            Expression expression6 = this.lineHeight;
            int iHashCode7 = iHashCode6 + (expression6 != null ? expression6.hashCode() : 0) + this.paddings.mo122799c();
            this._hash = Integer.valueOf(iHashCode7);
            return iHashCode7;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonParserKt.m123403j(jSONObject, "active_background_color", this.activeBackgroundColor, ParsingConvertersKt.m123464b());
            JsonParserKt.m123403j(jSONObject, "active_font_weight", this.activeFontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$writeToJSON$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonParserKt.m123403j(jSONObject, "active_text_color", this.activeTextColor, ParsingConvertersKt.m123464b());
            JsonParserKt.m123402i(jSONObject, "animation_duration", this.animationDuration);
            JsonParserKt.m123403j(jSONObject, "animation_type", this.animationType, new Function1<AnimationType, String>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$writeToJSON$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivTabs.TabTitleStyle.AnimationType v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivTabs.TabTitleStyle.AnimationType.INSTANCE.m128634b(v2);
                }
            });
            JsonParserKt.m123402i(jSONObject, "corner_radius", this.cornerRadius);
            DivCornersRadius divCornersRadius = this.cornersRadius;
            if (divCornersRadius != null) {
                jSONObject.put("corners_radius", divCornersRadius.mo124139u());
            }
            JsonParserKt.m123402i(jSONObject, "font_family", this.fontFamily);
            JsonParserKt.m123402i(jSONObject, "font_size", this.fontSize);
            JsonParserKt.m123403j(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$writeToJSON$3
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivSizeUnit v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivSizeUnit.INSTANCE.m128120b(v2);
                }
            });
            JsonParserKt.m123403j(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$writeToJSON$4
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonParserKt.m123403j(jSONObject, "inactive_background_color", this.inactiveBackgroundColor, ParsingConvertersKt.m123464b());
            JsonParserKt.m123403j(jSONObject, "inactive_font_weight", this.inactiveFontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivTabs$TabTitleStyle$writeToJSON$5
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonParserKt.m123403j(jSONObject, "inactive_text_color", this.inactiveTextColor, ParsingConvertersKt.m123464b());
            JsonParserKt.m123402i(jSONObject, "item_spacing", this.itemSpacing);
            JsonParserKt.m123402i(jSONObject, "letter_spacing", this.letterSpacing);
            JsonParserKt.m123402i(jSONObject, "line_height", this.lineHeight);
            DivEdgeInsets divEdgeInsets = this.paddings;
            if (divEdgeInsets != null) {
                jSONObject.put("paddings", divEdgeInsets.mo124139u());
            }
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f142616S = companion.m124188a(Double.valueOf(1.0d));
        Boolean bool = Boolean.FALSE;
        f142617T = companion.m124188a(bool);
        f142618U = companion.m124188a(bool);
        f142619V = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f142620W = companion.m124188a(bool);
        f142621X = companion.m124188a(0L);
        f142622Y = companion.m124188a(335544320);
        int i3 = 82;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Expression expression = null;
        Expression expression2 = null;
        f142623Z = new DivEdgeInsets(companion.m124188a(0L), expression, companion.m124188a(12L), companion.m124188a(12L), null == true ? 1 : 0, companion.m124188a(0L), expression2, i3, defaultConstructorMarker);
        f142624a0 = companion.m124188a(Boolean.TRUE);
        f142625b0 = new DivEdgeInsets(companion.m124188a(8L), expression, companion.m124188a(12L), companion.m124188a(12L), null == true ? 1 : 0, companion.m124188a(0L), expression2, i3, defaultConstructorMarker);
        f142626c0 = companion.m124188a(DivVisibility.VISIBLE);
        f142627d0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f142628e0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabs$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f142629f0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabs$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f142630g0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabs$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f142631h0 = new ValueValidator() { // from class: com.yandex.div2.me
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabs.m128550H(((Double) obj).doubleValue());
            }
        };
        f142632i0 = new ValueValidator() { // from class: com.yandex.div2.ne
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabs.m128551I(((Long) obj).longValue());
            }
        };
        f142633j0 = new ListValidator() { // from class: com.yandex.div2.oe
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivTabs.m128552J(list);
            }
        };
        f142634k0 = new ValueValidator() { // from class: com.yandex.div2.pe
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabs.m128553K(((Long) obj).longValue());
            }
        };
        f142635l0 = new ValueValidator() { // from class: com.yandex.div2.qe
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabs.m128554L(((Long) obj).longValue());
            }
        };
        f142636m0 = new ListValidator() { // from class: com.yandex.div2.re
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivTabs.m128555M(list);
            }
        };
        f142637n0 = new Function2<ParsingEnvironment, JSONObject, DivTabs>() { // from class: com.yandex.div2.DivTabs$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTabs invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivTabs.INSTANCE.m128581a(env, it);
            }
        };
    }

    public DivTabs(DivAccessibility divAccessibility, Expression expression, Expression expression2, Expression alpha, List list, DivBorder divBorder, Expression expression3, List list2, Expression dynamicHeight, List list3, DivFocus divFocus, Expression hasSeparator, DivSize height, String str, List items, DivLayoutProvider divLayoutProvider, DivEdgeInsets divEdgeInsets, DivEdgeInsets divEdgeInsets2, Expression restrictParentScroll, Expression expression4, Expression expression5, List list4, Expression selectedTab, Expression separatorColor, DivEdgeInsets separatorPaddings, Expression switchTabsByContentSwipeEnabled, TabTitleDelimiter tabTitleDelimiter, TabTitleStyle tabTitleStyle, DivEdgeInsets titlePaddings, List list5, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list6, List list7, List list8, Expression visibility, DivVisibilityAction divVisibilityAction, List list9, DivSize width) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(dynamicHeight, "dynamicHeight");
        Intrinsics.m151744j(hasSeparator, "hasSeparator");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(restrictParentScroll, "restrictParentScroll");
        Intrinsics.m151744j(selectedTab, "selectedTab");
        Intrinsics.m151744j(separatorColor, "separatorColor");
        Intrinsics.m151744j(separatorPaddings, "separatorPaddings");
        Intrinsics.m151744j(switchTabsByContentSwipeEnabled, "switchTabsByContentSwipeEnabled");
        Intrinsics.m151744j(titlePaddings, "titlePaddings");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        this.accessibility = divAccessibility;
        this.alignmentHorizontal = expression;
        this.alignmentVertical = expression2;
        this.alpha = alpha;
        this.background = list;
        this.border = divBorder;
        this.columnSpan = expression3;
        this.disappearActions = list2;
        this.dynamicHeight = dynamicHeight;
        this.extensions = list3;
        this.focus = divFocus;
        this.hasSeparator = hasSeparator;
        this.height = height;
        this.id = str;
        this.items = items;
        this.layoutProvider = divLayoutProvider;
        this.margins = divEdgeInsets;
        this.paddings = divEdgeInsets2;
        this.restrictParentScroll = restrictParentScroll;
        this.reuseId = expression4;
        this.rowSpan = expression5;
        this.selectedActions = list4;
        this.selectedTab = selectedTab;
        this.separatorColor = separatorColor;
        this.separatorPaddings = separatorPaddings;
        this.switchTabsByContentSwipeEnabled = switchTabsByContentSwipeEnabled;
        this.tabTitleDelimiter = tabTitleDelimiter;
        this.tabTitleStyle = tabTitleStyle;
        this.titlePaddings = titlePaddings;
        this.tooltips = list5;
        this.transform = divTransform;
        this.transitionChange = divChangeTransition;
        this.transitionIn = divAppearanceTransition;
        this.transitionOut = divAppearanceTransition2;
        this.transitionTriggers = list6;
        this.variableTriggers = list7;
        this.variables = list8;
        this.visibility = visibility;
        this.visibilityAction = divVisibilityAction;
        this.visibilityActions = list9;
        this.width = width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m128550H(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final boolean m128551I(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final boolean m128552J(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final boolean m128553K(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final boolean m128554L(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final boolean m128555M(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ DivTabs m128577j0(DivTabs divTabs, DivAccessibility divAccessibility, Expression expression, Expression expression2, Expression expression3, List list, DivBorder divBorder, Expression expression4, List list2, Expression expression5, List list3, DivFocus divFocus, Expression expression6, DivSize divSize, String str, List list4, DivLayoutProvider divLayoutProvider, DivEdgeInsets divEdgeInsets, DivEdgeInsets divEdgeInsets2, Expression expression7, Expression expression8, Expression expression9, List list5, Expression expression10, Expression expression11, DivEdgeInsets divEdgeInsets3, Expression expression12, TabTitleDelimiter tabTitleDelimiter, TabTitleStyle tabTitleStyle, DivEdgeInsets divEdgeInsets4, List list6, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list7, List list8, List list9, Expression expression13, DivVisibilityAction divVisibilityAction, List list10, DivSize divSize2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        DivAccessibility accessibility = (i3 & 1) != 0 ? divTabs.getAccessibility() : divAccessibility;
        Expression alignmentHorizontal = (i3 & 2) != 0 ? divTabs.getAlignmentHorizontal() : expression;
        Expression alignmentVertical = (i3 & 4) != 0 ? divTabs.getAlignmentVertical() : expression2;
        Expression alpha = (i3 & 8) != 0 ? divTabs.getAlpha() : expression3;
        List background = (i3 & 16) != 0 ? divTabs.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : list;
        DivBorder border = (i3 & 32) != 0 ? divTabs.getBorder() : divBorder;
        Expression columnSpan = (i3 & 64) != 0 ? divTabs.getColumnSpan() : expression4;
        List disappearActions = (i3 & 128) != 0 ? divTabs.getDisappearActions() : list2;
        Expression expression14 = (i3 & 256) != 0 ? divTabs.dynamicHeight : expression5;
        List extensions = (i3 & 512) != 0 ? divTabs.getExtensions() : list3;
        DivFocus focus = (i3 & 1024) != 0 ? divTabs.getFocus() : divFocus;
        Expression expression15 = (i3 & C13781a.f101803n) != 0 ? divTabs.hasSeparator : expression6;
        DivSize height = (i3 & 4096) != 0 ? divTabs.getHeight() : divSize;
        String id = (i3 & Segment.SIZE) != 0 ? divTabs.getId() : str;
        List list11 = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divTabs.items : list4;
        return divTabs.m128578i0(accessibility, alignmentHorizontal, alignmentVertical, alpha, background, border, columnSpan, disappearActions, expression14, extensions, focus, expression15, height, id, list11, (i3 & 32768) != 0 ? divTabs.getLayoutProvider() : divLayoutProvider, (i3 & 65536) != 0 ? divTabs.getMargins() : divEdgeInsets, (i3 & 131072) != 0 ? divTabs.getPaddings() : divEdgeInsets2, (i3 & 262144) != 0 ? divTabs.restrictParentScroll : expression7, (i3 & 524288) != 0 ? divTabs.getReuseId() : expression8, (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divTabs.getRowSpan() : expression9, (i3 & 2097152) != 0 ? divTabs.getSelectedActions() : list5, (i3 & 4194304) != 0 ? divTabs.selectedTab : expression10, (i3 & 8388608) != 0 ? divTabs.separatorColor : expression11, (i3 & 16777216) != 0 ? divTabs.separatorPaddings : divEdgeInsets3, (i3 & 33554432) != 0 ? divTabs.switchTabsByContentSwipeEnabled : expression12, (i3 & 67108864) != 0 ? divTabs.tabTitleDelimiter : tabTitleDelimiter, (i3 & 134217728) != 0 ? divTabs.tabTitleStyle : tabTitleStyle, (i3 & DriveFile.MODE_READ_ONLY) != 0 ? divTabs.titlePaddings : divEdgeInsets4, (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? divTabs.getTooltips() : list6, (i3 & 1073741824) != 0 ? divTabs.getTransform() : divTransform, (i3 & Integer.MIN_VALUE) != 0 ? divTabs.getTransitionChange() : divChangeTransition, (i4 & 1) != 0 ? divTabs.getTransitionIn() : divAppearanceTransition, (i4 & 2) != 0 ? divTabs.getTransitionOut() : divAppearanceTransition2, (i4 & 4) != 0 ? divTabs.getTransitionTriggers() : list7, (i4 & 8) != 0 ? divTabs.getVariableTriggers() : list8, (i4 & 16) != 0 ? divTabs.getVariables() : list9, (i4 & 32) != 0 ? divTabs.getVisibility() : expression13, (i4 & 64) != 0 ? divTabs.getVisibilityAction() : divVisibilityAction, (i4 & 128) != 0 ? divTabs.getVisibilityActions() : list10, (i4 & 256) != 0 ? divTabs.getWidth() : divSize2);
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: A, reason: from getter */
    public DivBorder getBorder() {
        return this.border;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: a, reason: from getter */
    public Expression getAlpha() {
        return this.alpha;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: b, reason: from getter */
    public List getIo.appmetrica.analytics.impl.G2.g java.lang.String() {
        return this.background;
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iM128580l0 = m128580l0();
        Iterator it = this.items.iterator();
        int iMo122799c = 0;
        while (it.hasNext()) {
            iMo122799c += ((Item) it.next()).mo122799c();
        }
        int i3 = iM128580l0 + iMo122799c;
        this._hash = Integer.valueOf(i3);
        return i3;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: d, reason: from getter */
    public DivTransform getTransform() {
        return this.transform;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: e, reason: from getter */
    public List getVisibilityActions() {
        return this.visibilityActions;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: f, reason: from getter */
    public Expression getColumnSpan() {
        return this.columnSpan;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: g, reason: from getter */
    public List getVariables() {
        return this.variables;
    }

    @Override // com.yandex.div2.DivBase
    public DivSize getHeight() {
        return this.height;
    }

    @Override // com.yandex.div2.DivBase
    public String getId() {
        return this.id;
    }

    @Override // com.yandex.div2.DivBase
    public Expression getVisibility() {
        return this.visibility;
    }

    @Override // com.yandex.div2.DivBase
    public DivSize getWidth() {
        return this.width;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: h, reason: from getter */
    public DivEdgeInsets getMargins() {
        return this.margins;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: i, reason: from getter */
    public Expression getRowSpan() {
        return this.rowSpan;
    }

    /* JADX INFO: renamed from: i0 */
    public DivTabs m128578i0(DivAccessibility accessibility, Expression alignmentHorizontal, Expression alignmentVertical, Expression alpha, List background, DivBorder border, Expression columnSpan, List disappearActions, Expression dynamicHeight, List extensions, DivFocus focus, Expression hasSeparator, DivSize height, String id, List items, DivLayoutProvider layoutProvider, DivEdgeInsets margins, DivEdgeInsets paddings, Expression restrictParentScroll, Expression reuseId, Expression rowSpan, List selectedActions, Expression selectedTab, Expression separatorColor, DivEdgeInsets separatorPaddings, Expression switchTabsByContentSwipeEnabled, TabTitleDelimiter tabTitleDelimiter, TabTitleStyle tabTitleStyle, DivEdgeInsets titlePaddings, List tooltips, DivTransform transform, DivChangeTransition transitionChange, DivAppearanceTransition transitionIn, DivAppearanceTransition transitionOut, List transitionTriggers, List variableTriggers, List variables, Expression visibility, DivVisibilityAction visibilityAction, List visibilityActions, DivSize width) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(dynamicHeight, "dynamicHeight");
        Intrinsics.m151744j(hasSeparator, "hasSeparator");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(restrictParentScroll, "restrictParentScroll");
        Intrinsics.m151744j(selectedTab, "selectedTab");
        Intrinsics.m151744j(separatorColor, "separatorColor");
        Intrinsics.m151744j(separatorPaddings, "separatorPaddings");
        Intrinsics.m151744j(switchTabsByContentSwipeEnabled, "switchTabsByContentSwipeEnabled");
        Intrinsics.m151744j(titlePaddings, "titlePaddings");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        return new DivTabs(accessibility, alignmentHorizontal, alignmentVertical, alpha, background, border, columnSpan, disappearActions, dynamicHeight, extensions, focus, hasSeparator, height, id, items, layoutProvider, margins, paddings, restrictParentScroll, reuseId, rowSpan, selectedActions, selectedTab, separatorColor, separatorPaddings, switchTabsByContentSwipeEnabled, tabTitleDelimiter, tabTitleStyle, titlePaddings, tooltips, transform, transitionChange, transitionIn, transitionOut, transitionTriggers, variableTriggers, variables, visibility, visibilityAction, visibilityActions, width);
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: j, reason: from getter */
    public Expression getReuseId() {
        return this.reuseId;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: k, reason: from getter */
    public Expression getAlignmentHorizontal() {
        return this.alignmentHorizontal;
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public List getVariableTriggers() {
        return this.variableTriggers;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: l, reason: from getter */
    public List getTooltips() {
        return this.tooltips;
    }

    /* JADX INFO: renamed from: l0 */
    public int m128580l0() {
        int iMo122799c;
        int iMo122799c2;
        int iMo122799c3;
        int iMo122799c4;
        int iMo122799c5;
        int iMo122799c6;
        int iMo122799c7;
        Integer num = this._propertiesHash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode();
        DivAccessibility accessibility = getAccessibility();
        int iMo122799c8 = 0;
        int iMo122799c9 = iHashCode + (accessibility != null ? accessibility.mo122799c() : 0);
        Expression alignmentHorizontal = getAlignmentHorizontal();
        int iHashCode2 = iMo122799c9 + (alignmentHorizontal != null ? alignmentHorizontal.hashCode() : 0);
        Expression alignmentVertical = getAlignmentVertical();
        int iHashCode3 = iHashCode2 + (alignmentVertical != null ? alignmentVertical.hashCode() : 0) + getAlpha().hashCode();
        List background = getIo.appmetrica.analytics.impl.G2.g java.lang.String();
        if (background != null) {
            Iterator it = background.iterator();
            iMo122799c = 0;
            while (it.hasNext()) {
                iMo122799c += ((DivBackground) it.next()).mo122799c();
            }
        } else {
            iMo122799c = 0;
        }
        int i3 = iHashCode3 + iMo122799c;
        DivBorder border = getBorder();
        int iMo122799c10 = i3 + (border != null ? border.mo122799c() : 0);
        Expression columnSpan = getColumnSpan();
        int iHashCode4 = iMo122799c10 + (columnSpan != null ? columnSpan.hashCode() : 0);
        List disappearActions = getDisappearActions();
        if (disappearActions != null) {
            Iterator it2 = disappearActions.iterator();
            iMo122799c2 = 0;
            while (it2.hasNext()) {
                iMo122799c2 += ((DivDisappearAction) it2.next()).mo122799c();
            }
        } else {
            iMo122799c2 = 0;
        }
        int iHashCode5 = iHashCode4 + iMo122799c2 + this.dynamicHeight.hashCode();
        List extensions = getExtensions();
        if (extensions != null) {
            Iterator it3 = extensions.iterator();
            iMo122799c3 = 0;
            while (it3.hasNext()) {
                iMo122799c3 += ((DivExtension) it3.next()).mo122799c();
            }
        } else {
            iMo122799c3 = 0;
        }
        int i4 = iHashCode5 + iMo122799c3;
        DivFocus focus = getFocus();
        int iMo122799c11 = i4 + (focus != null ? focus.mo122799c() : 0) + this.hasSeparator.hashCode() + getHeight().mo122799c();
        String id = getId();
        int iHashCode6 = iMo122799c11 + (id != null ? id.hashCode() : 0);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        int iMo122799c12 = iHashCode6 + (layoutProvider != null ? layoutProvider.mo122799c() : 0);
        DivEdgeInsets margins = getMargins();
        int iMo122799c13 = iMo122799c12 + (margins != null ? margins.mo122799c() : 0);
        DivEdgeInsets paddings = getPaddings();
        int iMo122799c14 = iMo122799c13 + (paddings != null ? paddings.mo122799c() : 0) + this.restrictParentScroll.hashCode();
        Expression reuseId = getReuseId();
        int iHashCode7 = iMo122799c14 + (reuseId != null ? reuseId.hashCode() : 0);
        Expression rowSpan = getRowSpan();
        int iHashCode8 = iHashCode7 + (rowSpan != null ? rowSpan.hashCode() : 0);
        List selectedActions = getSelectedActions();
        if (selectedActions != null) {
            Iterator it4 = selectedActions.iterator();
            iMo122799c4 = 0;
            while (it4.hasNext()) {
                iMo122799c4 += ((DivAction) it4.next()).mo122799c();
            }
        } else {
            iMo122799c4 = 0;
        }
        int iHashCode9 = iHashCode8 + iMo122799c4 + this.selectedTab.hashCode() + this.separatorColor.hashCode() + this.separatorPaddings.mo122799c() + this.switchTabsByContentSwipeEnabled.hashCode();
        TabTitleDelimiter tabTitleDelimiter = this.tabTitleDelimiter;
        int iMo122799c15 = iHashCode9 + (tabTitleDelimiter != null ? tabTitleDelimiter.mo122799c() : 0);
        TabTitleStyle tabTitleStyle = this.tabTitleStyle;
        int iMo122799c16 = iMo122799c15 + (tabTitleStyle != null ? tabTitleStyle.mo122799c() : 0) + this.titlePaddings.mo122799c();
        List tooltips = getTooltips();
        if (tooltips != null) {
            Iterator it5 = tooltips.iterator();
            iMo122799c5 = 0;
            while (it5.hasNext()) {
                iMo122799c5 += ((DivTooltip) it5.next()).mo122799c();
            }
        } else {
            iMo122799c5 = 0;
        }
        int i5 = iMo122799c16 + iMo122799c5;
        DivTransform transform = getTransform();
        int iMo122799c17 = i5 + (transform != null ? transform.mo122799c() : 0);
        DivChangeTransition transitionChange = getTransitionChange();
        int iMo122799c18 = iMo122799c17 + (transitionChange != null ? transitionChange.mo122799c() : 0);
        DivAppearanceTransition transitionIn = getTransitionIn();
        int iMo122799c19 = iMo122799c18 + (transitionIn != null ? transitionIn.mo122799c() : 0);
        DivAppearanceTransition transitionOut = getTransitionOut();
        int iMo122799c20 = iMo122799c19 + (transitionOut != null ? transitionOut.mo122799c() : 0);
        List transitionTriggers = getTransitionTriggers();
        int iHashCode10 = iMo122799c20 + (transitionTriggers != null ? transitionTriggers.hashCode() : 0);
        List variableTriggers = getVariableTriggers();
        if (variableTriggers != null) {
            Iterator it6 = variableTriggers.iterator();
            iMo122799c6 = 0;
            while (it6.hasNext()) {
                iMo122799c6 += ((DivTrigger) it6.next()).mo122799c();
            }
        } else {
            iMo122799c6 = 0;
        }
        int i6 = iHashCode10 + iMo122799c6;
        List variables = getVariables();
        if (variables != null) {
            Iterator it7 = variables.iterator();
            iMo122799c7 = 0;
            while (it7.hasNext()) {
                iMo122799c7 += ((DivVariable) it7.next()).mo122799c();
            }
        } else {
            iMo122799c7 = 0;
        }
        int iHashCode11 = i6 + iMo122799c7 + getVisibility().hashCode();
        DivVisibilityAction visibilityAction = getVisibilityAction();
        int iMo122799c21 = iHashCode11 + (visibilityAction != null ? visibilityAction.mo122799c() : 0);
        List visibilityActions = getVisibilityActions();
        if (visibilityActions != null) {
            Iterator it8 = visibilityActions.iterator();
            while (it8.hasNext()) {
                iMo122799c8 += ((DivVisibilityAction) it8.next()).mo122799c();
            }
        }
        int iMo122799c22 = iMo122799c21 + iMo122799c8 + getWidth().mo122799c();
        this._propertiesHash = Integer.valueOf(iMo122799c22);
        return iMo122799c22;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: m, reason: from getter */
    public DivAppearanceTransition getTransitionOut() {
        return this.transitionOut;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: n, reason: from getter */
    public DivChangeTransition getTransitionChange() {
        return this.transitionChange;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: o, reason: from getter */
    public List getDisappearActions() {
        return this.disappearActions;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: p, reason: from getter */
    public List getTransitionTriggers() {
        return this.transitionTriggers;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: q, reason: from getter */
    public List getExtensions() {
        return this.extensions;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: r, reason: from getter */
    public Expression getAlignmentVertical() {
        return this.alignmentVertical;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: s, reason: from getter */
    public DivFocus getFocus() {
        return this.focus;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: t, reason: from getter */
    public DivAccessibility getAccessibility() {
        return this.accessibility;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        DivAccessibility accessibility = getAccessibility();
        if (accessibility != null) {
            jSONObject.put("accessibility", accessibility.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, "alignment_horizontal", getAlignmentHorizontal(), new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivTabs$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "alignment_vertical", getAlignmentVertical(), new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivTabs$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonParserKt.m123402i(jSONObject, "alpha", getAlpha());
        JsonParserKt.m123399f(jSONObject, C23480G2.f163257g, getIo.appmetrica.analytics.impl.G2.g java.lang.String());
        DivBorder border = getBorder();
        if (border != null) {
            jSONObject.put("border", border.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "column_span", getColumnSpan());
        JsonParserKt.m123399f(jSONObject, "disappear_actions", getDisappearActions());
        JsonParserKt.m123402i(jSONObject, "dynamic_height", this.dynamicHeight);
        JsonParserKt.m123399f(jSONObject, "extensions", getExtensions());
        DivFocus focus = getFocus();
        if (focus != null) {
            jSONObject.put("focus", focus.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "has_separator", this.hasSeparator);
        DivSize height = getHeight();
        if (height != null) {
            jSONObject.put("height", height.mo124139u());
        }
        JsonParserKt.m123401h(jSONObject, "id", getId(), null, 4, null);
        JsonParserKt.m123399f(jSONObject, "items", this.items);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        if (layoutProvider != null) {
            jSONObject.put("layout_provider", layoutProvider.mo124139u());
        }
        DivEdgeInsets margins = getMargins();
        if (margins != null) {
            jSONObject.put("margins", margins.mo124139u());
        }
        DivEdgeInsets paddings = getPaddings();
        if (paddings != null) {
            jSONObject.put("paddings", paddings.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "restrict_parent_scroll", this.restrictParentScroll);
        JsonParserKt.m123402i(jSONObject, "reuse_id", getReuseId());
        JsonParserKt.m123402i(jSONObject, "row_span", getRowSpan());
        JsonParserKt.m123399f(jSONObject, "selected_actions", getSelectedActions());
        JsonParserKt.m123402i(jSONObject, "selected_tab", this.selectedTab);
        JsonParserKt.m123403j(jSONObject, "separator_color", this.separatorColor, ParsingConvertersKt.m123464b());
        DivEdgeInsets divEdgeInsets = this.separatorPaddings;
        if (divEdgeInsets != null) {
            jSONObject.put("separator_paddings", divEdgeInsets.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "switch_tabs_by_content_swipe_enabled", this.switchTabsByContentSwipeEnabled);
        TabTitleDelimiter tabTitleDelimiter = this.tabTitleDelimiter;
        if (tabTitleDelimiter != null) {
            jSONObject.put("tab_title_delimiter", tabTitleDelimiter.mo124139u());
        }
        TabTitleStyle tabTitleStyle = this.tabTitleStyle;
        if (tabTitleStyle != null) {
            jSONObject.put("tab_title_style", tabTitleStyle.mo124139u());
        }
        DivEdgeInsets divEdgeInsets2 = this.titlePaddings;
        if (divEdgeInsets2 != null) {
            jSONObject.put("title_paddings", divEdgeInsets2.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "tooltips", getTooltips());
        DivTransform transform = getTransform();
        if (transform != null) {
            jSONObject.put("transform", transform.mo124139u());
        }
        DivChangeTransition transitionChange = getTransitionChange();
        if (transitionChange != null) {
            jSONObject.put("transition_change", transitionChange.mo124139u());
        }
        DivAppearanceTransition transitionIn = getTransitionIn();
        if (transitionIn != null) {
            jSONObject.put("transition_in", transitionIn.mo124139u());
        }
        DivAppearanceTransition transitionOut = getTransitionOut();
        if (transitionOut != null) {
            jSONObject.put("transition_out", transitionOut.mo124139u());
        }
        JsonParserKt.m123400g(jSONObject, "transition_triggers", getTransitionTriggers(), new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivTabs$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "tabs", null, 4, null);
        JsonParserKt.m123399f(jSONObject, "variable_triggers", getVariableTriggers());
        JsonParserKt.m123399f(jSONObject, "variables", getVariables());
        JsonParserKt.m123403j(jSONObject, "visibility", getVisibility(), new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivTabs$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivVisibility v2) {
                Intrinsics.m151744j(v2, "v");
                return DivVisibility.INSTANCE.m129680b(v2);
            }
        });
        DivVisibilityAction visibilityAction = getVisibilityAction();
        if (visibilityAction != null) {
            jSONObject.put("visibility_action", visibilityAction.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "visibility_actions", getVisibilityActions());
        DivSize width = getWidth();
        if (width != null) {
            jSONObject.put("width", width.mo124139u());
        }
        return jSONObject;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: v, reason: from getter */
    public DivEdgeInsets getPaddings() {
        return this.paddings;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: w, reason: from getter */
    public List getSelectedActions() {
        return this.selectedActions;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: x, reason: from getter */
    public DivLayoutProvider getLayoutProvider() {
        return this.layoutProvider;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: y, reason: from getter */
    public DivVisibilityAction getVisibilityAction() {
        return this.visibilityAction;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: z, reason: from getter */
    public DivAppearanceTransition getTransitionIn() {
        return this.transitionIn;
    }
}
