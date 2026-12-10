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
import p493x1.AbstractC28160c;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bV\b\u0016\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004¦\u0001§\u0001Bé\u0004\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0014\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010#\u0012\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u0006\u0012\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0006\u0012\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0014\u0012\b\b\u0002\u00106\u001a\u000205\u0012\b\b\u0002\u00108\u001a\u000207\u0012\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u0014\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010?\u0012\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010\u0014\u0012\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u0006\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J\u0012\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010\u0014\u0012\b\b\u0002\u0010M\u001a\u00020!¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0007H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJï\u0004\u0010U\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00062\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00142\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00142\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010/\u001a\u0004\u0018\u00010,2\n\b\u0002\u00100\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00062\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00062\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u00142\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00108\u001a\u0002072\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00142\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010?2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u00142\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u00142\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010\u00142\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u00062\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010\u00142\b\b\u0002\u0010M\u001a\u00020!H\u0016¢\u0006\u0004\bU\u0010VR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u0010\\R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010\\\u001a\u0004\b`\u0010aR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bb\u0010\\\u001a\u0004\bc\u0010aR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010\\\u001a\u0004\bW\u0010aR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010\\R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\b[\u0010hR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010\\\u001a\u0004\bb\u0010aR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010g\u001a\u0004\bn\u0010hR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010g\u001a\u0004\bp\u0010hR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u001a\u0010\"\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bn\u0010u\u001a\u0004\bv\u0010wR\u001c\u0010$\u001a\u0004\u0018\u00010#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010\\R\u0016\u0010&\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010^R\u0016\u0010'\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010^R\u0016\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010|R\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010}\u001a\u0004\b~\u0010\u007fR\u001f\u0010-\u001a\u0004\u0018\u00010,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0005\be\u0010\u0082\u0001R\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\\R\u001f\u0010/\u001a\u0004\u0018\u00010,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b~\u0010\u0081\u0001\u001a\u0006\b\u0080\u0001\u0010\u0082\u0001R\u0017\u00100\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010yR#\u00101\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0085\u0001\u0010\\\u001a\u0004\bi\u0010aR\"\u00102\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010\\\u001a\u0004\bf\u0010aR$\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010g\u001a\u0005\b\u0083\u0001\u0010hR\u0016\u00106\u001a\u0002058\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u00108\u001a\u0002078\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R#\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008b\u0001\u0010g\u001a\u0004\bm\u0010hR\u001f\u0010<\u001a\u0004\u0018\u00010;8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b]\u0010\u008e\u0001R\u001f\u0010>\u001a\u0004\u0018\u00010=8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0005\bq\u0010\u0091\u0001R \u0010@\u001a\u0004\u0018\u00010?8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0085\u0001\u0010\u0094\u0001R\u001f\u0010A\u001a\u0004\u0018\u00010?8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u0093\u0001\u001a\u0005\bo\u0010\u0094\u0001R#\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0096\u0001\u0010g\u001a\u0004\bx\u0010hR$\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010g\u001a\u0005\b\u0098\u0001\u0010hR#\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0099\u0001\u0010g\u001a\u0004\bd\u0010hR\"\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u00068\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\\\u001a\u0005\b\u009b\u0001\u0010aR \u0010K\u001a\u0004\u0018\u00010J8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u0084\u0001\u0010\u009e\u0001R#\u0010L\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u009f\u0001\u0010g\u001a\u0004\b_\u0010hR\u001c\u0010M\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b \u0001\u0010u\u001a\u0005\b¡\u0001\u0010wR\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010\u00078\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001¨\u0006¨\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivIndicator;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "", "activeItemColor", "", "activeItemSize", "Lcom/yandex/div2/DivRoundedRectangleShape;", "activeShape", "Lcom/yandex/div2/DivAlignmentHorizontal;", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "alignmentVertical", "alpha", "Lcom/yandex/div2/DivIndicator$Animation;", "animation", "", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivBorder;", "border", "", "columnSpan", "Lcom/yandex/div2/DivDisappearAction;", "disappearActions", "Lcom/yandex/div2/DivExtension;", "extensions", "Lcom/yandex/div2/DivFocus;", "focus", "Lcom/yandex/div2/DivSize;", "height", "", "id", "inactiveItemColor", "inactiveMinimumShape", "inactiveShape", "Lcom/yandex/div2/DivIndicatorItemPlacement;", "itemsPlacement", "Lcom/yandex/div2/DivLayoutProvider;", "layoutProvider", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "minimumItemSize", "paddings", "pagerId", "reuseId", "rowSpan", "Lcom/yandex/div2/DivAction;", "selectedActions", "Lcom/yandex/div2/DivShape;", "shape", "Lcom/yandex/div2/DivFixedSize;", "spaceBetweenCenters", "Lcom/yandex/div2/DivTooltip;", "tooltips", "Lcom/yandex/div2/DivTransform;", "transform", "Lcom/yandex/div2/DivChangeTransition;", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransition;", "transitionIn", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", "Lcom/yandex/div2/DivTrigger;", "variableTriggers", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div2/DivVisibility;", "visibility", "Lcom/yandex/div2/DivVisibilityAction;", "visibilityAction", "visibilityActions", "width", "<init>", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivRoundedRectangleShape;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivRoundedRectangleShape;Lcom/yandex/div2/DivRoundedRectangleShape;Lcom/yandex/div2/DivIndicatorItemPlacement;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/lang/String;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivShape;Lcom/yandex/div2/DivFixedSize;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "i0", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivRoundedRectangleShape;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivRoundedRectangleShape;Lcom/yandex/div2/DivRoundedRectangleShape;Lcom/yandex/div2/DivIndicatorItemPlacement;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/lang/String;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivShape;Lcom/yandex/div2/DivFixedSize;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivIndicator;", "a", "Lcom/yandex/div2/DivAccessibility;", "t", "()Lcom/yandex/div2/DivAccessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivRoundedRectangleShape;", "e", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/json/expressions/Expression;", "f", "r", "g", "h", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "Lcom/yandex/div2/DivBorder;", "A", "()Lcom/yandex/div2/DivBorder;", "l", "o", "m", CampaignEx.JSON_KEY_AD_Q, C13832nb.f102296q, "Lcom/yandex/div2/DivFocus;", "s", "()Lcom/yandex/div2/DivFocus;", "Lcom/yandex/div2/DivSize;", "getHeight", "()Lcom/yandex/div2/DivSize;", TtmlNode.TAG_P, "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/yandex/div2/DivIndicatorItemPlacement;", "Lcom/yandex/div2/DivLayoutProvider;", "x", "()Lcom/yandex/div2/DivLayoutProvider;", "v", "Lcom/yandex/div2/DivEdgeInsets;", "()Lcom/yandex/div2/DivEdgeInsets;", "w", "y", "z", "B", "C", "Lcom/yandex/div2/DivShape;", "D", "Lcom/yandex/div2/DivFixedSize;", "E", "F", "Lcom/yandex/div2/DivTransform;", "()Lcom/yandex/div2/DivTransform;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/yandex/div2/DivChangeTransition;", "()Lcom/yandex/div2/DivChangeTransition;", "H", "Lcom/yandex/div2/DivAppearanceTransition;", "()Lcom/yandex/div2/DivAppearanceTransition;", "I", "J", "K", "k0", "L", "M", "getVisibility", "N", "Lcom/yandex/div2/DivVisibilityAction;", "()Lcom/yandex/div2/DivVisibilityAction;", "O", "P", "getWidth", "Q", "Ljava/lang/Integer;", "_hash", "R", "Animation", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivIndicator implements JSONSerializable, Hashable, DivBase {

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: S */
    private static final Expression f139791S;

    /* JADX INFO: renamed from: T */
    private static final Expression f139792T;

    /* JADX INFO: renamed from: U */
    private static final Expression f139793U;

    /* JADX INFO: renamed from: V */
    private static final Expression f139794V;

    /* JADX INFO: renamed from: W */
    private static final DivSize.WrapContent f139795W;

    /* JADX INFO: renamed from: X */
    private static final Expression f139796X;

    /* JADX INFO: renamed from: Y */
    private static final Expression f139797Y;

    /* JADX INFO: renamed from: Z */
    private static final DivShape.RoundedRectangle f139798Z;

    /* JADX INFO: renamed from: a0 */
    private static final DivFixedSize f139799a0;

    /* JADX INFO: renamed from: b0 */
    private static final Expression f139800b0;

    /* JADX INFO: renamed from: c0 */
    private static final DivSize.MatchParent f139801c0;

    /* JADX INFO: renamed from: d0 */
    private static final TypeHelper f139802d0;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f139803e0;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f139804f0;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f139805g0;

    /* JADX INFO: renamed from: h0 */
    private static final ValueValidator f139806h0;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f139807i0;

    /* JADX INFO: renamed from: j0 */
    private static final ValueValidator f139808j0;

    /* JADX INFO: renamed from: k0 */
    private static final ValueValidator f139809k0;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f139810l0;

    /* JADX INFO: renamed from: m0 */
    private static final ListValidator f139811m0;

    /* JADX INFO: renamed from: n0 */
    private static final Function2 f139812n0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Expression rowSpan;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final List selectedActions;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final DivShape shape;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final DivFixedSize spaceBetweenCenters;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final List tooltips;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final DivTransform transform;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final DivChangeTransition transitionChange;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionIn;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionOut;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final List transitionTriggers;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final List variableTriggers;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final List variables;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final Expression visibility;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final DivVisibilityAction visibilityAction;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final List visibilityActions;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final DivSize width;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivAccessibility accessibility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Expression activeItemColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Expression activeItemSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DivRoundedRectangleShape activeShape;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Expression alignmentHorizontal;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Expression alignmentVertical;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Expression alpha;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Expression animation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List background;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DivBorder border;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Expression columnSpan;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final List disappearActions;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final List extensions;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DivFocus focus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final DivSize height;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Expression inactiveItemColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final DivRoundedRectangleShape inactiveMinimumShape;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final DivRoundedRectangleShape inactiveShape;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final DivIndicatorItemPlacement itemsPlacement;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final DivLayoutProvider layoutProvider;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final DivEdgeInsets margins;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Expression minimumItemSize;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final DivEdgeInsets paddings;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final String pagerId;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Expression reuseId;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div2/DivIndicator$Animation;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Converter", "f", "g", "h", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum Animation {
        SCALE("scale"),
        WORM("worm"),
        SLIDER("slider");


        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        private static final Function1 f139857d = new Function1<String, Animation>() { // from class: com.yandex.div2.DivIndicator$Animation$Converter$FROM_STRING$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivIndicator.Animation invoke(String string) {
                Intrinsics.m151744j(string, "string");
                DivIndicator.Animation animation = DivIndicator.Animation.SCALE;
                if (Intrinsics.m151739e(string, animation.value)) {
                    return animation;
                }
                DivIndicator.Animation animation2 = DivIndicator.Animation.WORM;
                if (Intrinsics.m151739e(string, animation2.value)) {
                    return animation2;
                }
                DivIndicator.Animation animation3 = DivIndicator.Animation.SLIDER;
                if (Intrinsics.m151739e(string, animation3.value)) {
                    return animation3;
                }
                return null;
            }
        };

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String value;

        /* JADX INFO: renamed from: com.yandex.div2.DivIndicator$Animation$Converter, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivIndicator$Animation$Converter;", "", "<init>", "()V", "Lcom/yandex/div2/DivIndicator$Animation;", "obj", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivIndicator$Animation;)Ljava/lang/String;", "Lkotlin/Function1;", "FROM_STRING", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function1 m126638a() {
                return Animation.f139857d;
            }

            /* JADX INFO: renamed from: b */
            public final String m126639b(Animation obj) {
                Intrinsics.m151744j(obj, "obj");
                return obj.value;
            }
        }

        Animation(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0013R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0013R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00160.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00101R\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002050.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002050\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u000eR\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006;"}, m150671d2 = {"Lcom/yandex/div2/DivIndicator$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivIndicator;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivIndicator;", "Lcom/yandex/div/json/expressions/Expression;", "", "ACTIVE_ITEM_COLOR_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "", "ACTIVE_ITEM_SIZE_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/ValueValidator;", "ACTIVE_ITEM_SIZE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_DEFAULT_VALUE", "ALPHA_VALIDATOR", "Lcom/yandex/div2/DivIndicator$Animation;", "ANIMATION_DEFAULT_VALUE", "", "COLUMN_SPAN_VALIDATOR", "Lcom/yandex/div2/DivSize$WrapContent;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "INACTIVE_ITEM_COLOR_DEFAULT_VALUE", "MINIMUM_ITEM_SIZE_DEFAULT_VALUE", "MINIMUM_ITEM_SIZE_VALIDATOR", "ROW_SPAN_VALIDATOR", "Lcom/yandex/div2/DivShape$RoundedRectangle;", "SHAPE_DEFAULT_VALUE", "Lcom/yandex/div2/DivShape$RoundedRectangle;", "Lcom/yandex/div2/DivFixedSize;", "SPACE_BETWEEN_CENTERS_DEFAULT_VALUE", "Lcom/yandex/div2/DivFixedSize;", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div2/DivTransitionTrigger;", "TRANSITION_TRIGGERS_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "TYPE_HELPER_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentVertical;", "TYPE_HELPER_ALIGNMENT_VERTICAL", "TYPE_HELPER_ANIMATION", "Lcom/yandex/div2/DivVisibility;", "TYPE_HELPER_VISIBILITY", "VISIBILITY_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "WIDTH_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivIndicator m126641a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivAccessibility divAccessibility = (DivAccessibility) JsonParser.m123345C(json, "accessibility", DivAccessibility.INSTANCE.m124609b(), logger, env);
            Function1 function1M123467e = ParsingConvertersKt.m123467e();
            Expression expression = DivIndicator.f139791S;
            TypeHelper typeHelper = TypeHelpersKt.f135656f;
            Expression expressionM123356N = JsonParser.m123356N(json, "active_item_color", function1M123467e, logger, env, expression, typeHelper);
            if (expressionM123356N == null) {
                expressionM123356N = DivIndicator.f139791S;
            }
            Expression expression2 = expressionM123356N;
            Function1 function1M123465c = ParsingConvertersKt.m123465c();
            ValueValidator valueValidator = DivIndicator.f139806h0;
            Expression expression3 = DivIndicator.f139792T;
            TypeHelper typeHelper2 = TypeHelpersKt.f135654d;
            Expression expressionM123354L = JsonParser.m123354L(json, "active_item_size", function1M123465c, valueValidator, logger, env, expression3, typeHelper2);
            if (expressionM123354L == null) {
                expressionM123354L = DivIndicator.f139792T;
            }
            Expression expression4 = expressionM123354L;
            DivRoundedRectangleShape.Companion companion = DivRoundedRectangleShape.INSTANCE;
            DivRoundedRectangleShape divRoundedRectangleShape = (DivRoundedRectangleShape) JsonParser.m123345C(json, "active_shape", companion.m127642b(), logger, env);
            Expression expressionM123355M = JsonParser.m123355M(json, "alignment_horizontal", DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, DivIndicator.f139802d0);
            Expression expressionM123355M2 = JsonParser.m123355M(json, "alignment_vertical", DivAlignmentVertical.INSTANCE.m124794a(), logger, env, DivIndicator.f139803e0);
            Expression expressionM123354L2 = JsonParser.m123354L(json, "alpha", ParsingConvertersKt.m123465c(), DivIndicator.f139807i0, logger, env, DivIndicator.f139793U, typeHelper2);
            if (expressionM123354L2 == null) {
                expressionM123354L2 = DivIndicator.f139793U;
            }
            Expression expression5 = expressionM123354L2;
            Expression expressionM123356N2 = JsonParser.m123356N(json, "animation", Animation.INSTANCE.m126638a(), logger, env, DivIndicator.f139794V, DivIndicator.f139804f0);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivIndicator.f139794V;
            }
            Expression expression6 = expressionM123356N2;
            List listM123362T = JsonParser.m123362T(json, C23480G2.f163257g, DivBackground.INSTANCE.m124916b(), logger, env);
            DivBorder divBorder = (DivBorder) JsonParser.m123345C(json, "border", DivBorder.INSTANCE.m124987b(), logger, env);
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator2 = DivIndicator.f139808j0;
            TypeHelper typeHelper3 = TypeHelpersKt.f135652b;
            Expression expressionM123353K = JsonParser.m123353K(json, "column_span", function1M123466d, valueValidator2, logger, env, typeHelper3);
            List listM123362T2 = JsonParser.m123362T(json, "disappear_actions", DivDisappearAction.INSTANCE.m125563b(), logger, env);
            List listM123362T3 = JsonParser.m123362T(json, "extensions", DivExtension.INSTANCE.m125703b(), logger, env);
            DivFocus divFocus = (DivFocus) JsonParser.m123345C(json, "focus", DivFocus.INSTANCE.m125877b(), logger, env);
            DivSize.Companion companion2 = DivSize.INSTANCE;
            DivSize divSize = (DivSize) JsonParser.m123345C(json, "height", companion2.m128100b(), logger, env);
            if (divSize == null) {
                divSize = DivIndicator.f139795W;
            }
            DivSize divSize2 = divSize;
            Intrinsics.m151743i(divSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
            String str = (String) JsonParser.m123347E(json, "id", logger, env);
            Expression expressionM123356N3 = JsonParser.m123356N(json, "inactive_item_color", ParsingConvertersKt.m123467e(), logger, env, DivIndicator.f139796X, typeHelper);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivIndicator.f139796X;
            }
            Expression expression7 = expressionM123356N3;
            DivRoundedRectangleShape divRoundedRectangleShape2 = (DivRoundedRectangleShape) JsonParser.m123345C(json, "inactive_minimum_shape", companion.m127642b(), logger, env);
            DivRoundedRectangleShape divRoundedRectangleShape3 = (DivRoundedRectangleShape) JsonParser.m123345C(json, "inactive_shape", companion.m127642b(), logger, env);
            DivIndicatorItemPlacement divIndicatorItemPlacement = (DivIndicatorItemPlacement) JsonParser.m123345C(json, "items_placement", DivIndicatorItemPlacement.INSTANCE.m126654b(), logger, env);
            DivLayoutProvider divLayoutProvider = (DivLayoutProvider) JsonParser.m123345C(json, "layout_provider", DivLayoutProvider.INSTANCE.m127068b(), logger, env);
            DivEdgeInsets.Companion companion3 = DivEdgeInsets.INSTANCE;
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", companion3.m125648b(), logger, env);
            Expression expressionM123354L3 = JsonParser.m123354L(json, "minimum_item_size", ParsingConvertersKt.m123465c(), DivIndicator.f139809k0, logger, env, DivIndicator.f139797Y, typeHelper2);
            if (expressionM123354L3 == null) {
                expressionM123354L3 = DivIndicator.f139797Y;
            }
            Expression expression8 = expressionM123354L3;
            DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", companion3.m125648b(), logger, env);
            String str2 = (String) JsonParser.m123347E(json, "pager_id", logger, env);
            Expression expressionM123352J = JsonParser.m123352J(json, "reuse_id", logger, env, TypeHelpersKt.f135653c);
            Expression expressionM123353K2 = JsonParser.m123353K(json, "row_span", ParsingConvertersKt.m123466d(), DivIndicator.f139810l0, logger, env, typeHelper3);
            List listM123362T4 = JsonParser.m123362T(json, "selected_actions", DivAction.INSTANCE.m124647b(), logger, env);
            DivShape divShape = (DivShape) JsonParser.m123345C(json, "shape", DivShape.INSTANCE.m128076b(), logger, env);
            if (divShape == null) {
                divShape = DivIndicator.f139798Z;
            }
            DivShape divShape2 = divShape;
            Intrinsics.m151743i(divShape2, "JsonParser.readOptional(…v) ?: SHAPE_DEFAULT_VALUE");
            DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, "space_between_centers", DivFixedSize.INSTANCE.m125855b(), logger, env);
            if (divFixedSize == null) {
                divFixedSize = DivIndicator.f139799a0;
            }
            DivFixedSize divFixedSize2 = divFixedSize;
            Intrinsics.m151743i(divFixedSize2, "JsonParser.readOptional(…EEN_CENTERS_DEFAULT_VALUE");
            List listM123362T5 = JsonParser.m123362T(json, "tooltips", DivTooltip.INSTANCE.m129346b(), logger, env);
            DivTransform divTransform = (DivTransform) JsonParser.m123345C(json, "transform", DivTransform.INSTANCE.m129380b(), logger, env);
            DivChangeTransition divChangeTransition = (DivChangeTransition) JsonParser.m123345C(json, "transition_change", DivChangeTransition.INSTANCE.m125061b(), logger, env);
            DivAppearanceTransition.Companion companion4 = DivAppearanceTransition.INSTANCE;
            DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_in", companion4.m124879b(), logger, env);
            DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_out", companion4.m124879b(), logger, env);
            List listM123359Q = JsonParser.m123359Q(json, "transition_triggers", DivTransitionTrigger.INSTANCE.m129400a(), DivIndicator.f139811m0, logger, env);
            List listM123362T6 = JsonParser.m123362T(json, "variable_triggers", DivTrigger.INSTANCE.m129410b(), logger, env);
            List listM123362T7 = JsonParser.m123362T(json, "variables", DivVariable.INSTANCE.m129469b(), logger, env);
            Expression expressionM123356N4 = JsonParser.m123356N(json, "visibility", DivVisibility.INSTANCE.m129679a(), logger, env, DivIndicator.f139800b0, DivIndicator.f139805g0);
            if (expressionM123356N4 == null) {
                expressionM123356N4 = DivIndicator.f139800b0;
            }
            DivVisibilityAction.Companion companion5 = DivVisibilityAction.INSTANCE;
            DivVisibilityAction divVisibilityAction = (DivVisibilityAction) JsonParser.m123345C(json, "visibility_action", companion5.m129697b(), logger, env);
            List listM123362T8 = JsonParser.m123362T(json, "visibility_actions", companion5.m129697b(), logger, env);
            DivSize divSize3 = (DivSize) JsonParser.m123345C(json, "width", companion2.m128100b(), logger, env);
            if (divSize3 == null) {
                divSize3 = DivIndicator.f139801c0;
            }
            Intrinsics.m151743i(divSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
            return new DivIndicator(divAccessibility, expression2, expression4, divRoundedRectangleShape, expressionM123355M, expressionM123355M2, expression5, expression6, listM123362T, divBorder, expressionM123353K, listM123362T2, listM123362T3, divFocus, divSize2, str, expression7, divRoundedRectangleShape2, divRoundedRectangleShape3, divIndicatorItemPlacement, divLayoutProvider, divEdgeInsets, expression8, divEdgeInsets2, str2, expressionM123352J, expressionM123353K2, listM123362T4, divShape2, divFixedSize2, listM123362T5, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123359Q, listM123362T6, listM123362T7, expressionM123356N4, divVisibilityAction, listM123362T8, divSize3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f139791S = companion.m124188a(16768096);
        f139792T = companion.m124188a(Double.valueOf(1.3d));
        f139793U = companion.m124188a(Double.valueOf(1.0d));
        f139794V = companion.m124188a(Animation.SCALE);
        Expression expression = null;
        f139795W = new DivSize.WrapContent(new DivWrapContentSize(expression, null, null, 7, null));
        f139796X = companion.m124188a(865180853);
        f139797Y = companion.m124188a(Double.valueOf(0.5d));
        Object[] objArr = null == true ? 1 : 0;
        f139798Z = new DivShape.RoundedRectangle(new DivRoundedRectangleShape(expression, null == true ? 1 : 0, null == true ? 1 : 0, null, objArr, 31, null));
        int i3 = 1;
        f139799a0 = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(15L), i3, null == true ? 1 : 0);
        f139800b0 = companion.m124188a(DivVisibility.VISIBLE);
        f139801c0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, i3, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f139802d0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivIndicator$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f139803e0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivIndicator$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f139804f0 = companion2.m123481a(ArraysKt.m150994p0(Animation.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivIndicator$Companion$TYPE_HELPER_ANIMATION$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivIndicator.Animation);
            }
        });
        f139805g0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivIndicator$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f139806h0 = new ValueValidator() { // from class: com.yandex.div2.q6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivIndicator.m126604H(((Double) obj).doubleValue());
            }
        };
        f139807i0 = new ValueValidator() { // from class: com.yandex.div2.r6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivIndicator.m126605I(((Double) obj).doubleValue());
            }
        };
        f139808j0 = new ValueValidator() { // from class: com.yandex.div2.s6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivIndicator.m126606J(((Long) obj).longValue());
            }
        };
        f139809k0 = new ValueValidator() { // from class: com.yandex.div2.t6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivIndicator.m126607K(((Double) obj).doubleValue());
            }
        };
        f139810l0 = new ValueValidator() { // from class: com.yandex.div2.u6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivIndicator.m126608L(((Long) obj).longValue());
            }
        };
        f139811m0 = new ListValidator() { // from class: com.yandex.div2.v6
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivIndicator.m126609M(list);
            }
        };
        f139812n0 = new Function2<ParsingEnvironment, JSONObject, DivIndicator>() { // from class: com.yandex.div2.DivIndicator$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivIndicator invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivIndicator.INSTANCE.m126641a(env, it);
            }
        };
    }

    public DivIndicator(DivAccessibility divAccessibility, Expression activeItemColor, Expression activeItemSize, DivRoundedRectangleShape divRoundedRectangleShape, Expression expression, Expression expression2, Expression alpha, Expression animation, List list, DivBorder divBorder, Expression expression3, List list2, List list3, DivFocus divFocus, DivSize height, String str, Expression inactiveItemColor, DivRoundedRectangleShape divRoundedRectangleShape2, DivRoundedRectangleShape divRoundedRectangleShape3, DivIndicatorItemPlacement divIndicatorItemPlacement, DivLayoutProvider divLayoutProvider, DivEdgeInsets divEdgeInsets, Expression minimumItemSize, DivEdgeInsets divEdgeInsets2, String str2, Expression expression4, Expression expression5, List list4, DivShape shape, DivFixedSize spaceBetweenCenters, List list5, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list6, List list7, List list8, Expression visibility, DivVisibilityAction divVisibilityAction, List list9, DivSize width) {
        Intrinsics.m151744j(activeItemColor, "activeItemColor");
        Intrinsics.m151744j(activeItemSize, "activeItemSize");
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(animation, "animation");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(inactiveItemColor, "inactiveItemColor");
        Intrinsics.m151744j(minimumItemSize, "minimumItemSize");
        Intrinsics.m151744j(shape, "shape");
        Intrinsics.m151744j(spaceBetweenCenters, "spaceBetweenCenters");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        this.accessibility = divAccessibility;
        this.activeItemColor = activeItemColor;
        this.activeItemSize = activeItemSize;
        this.activeShape = divRoundedRectangleShape;
        this.alignmentHorizontal = expression;
        this.alignmentVertical = expression2;
        this.alpha = alpha;
        this.animation = animation;
        this.background = list;
        this.border = divBorder;
        this.columnSpan = expression3;
        this.disappearActions = list2;
        this.extensions = list3;
        this.focus = divFocus;
        this.height = height;
        this.id = str;
        this.inactiveItemColor = inactiveItemColor;
        this.inactiveMinimumShape = divRoundedRectangleShape2;
        this.inactiveShape = divRoundedRectangleShape3;
        this.itemsPlacement = divIndicatorItemPlacement;
        this.layoutProvider = divLayoutProvider;
        this.margins = divEdgeInsets;
        this.minimumItemSize = minimumItemSize;
        this.paddings = divEdgeInsets2;
        this.pagerId = str2;
        this.reuseId = expression4;
        this.rowSpan = expression5;
        this.selectedActions = list4;
        this.shape = shape;
        this.spaceBetweenCenters = spaceBetweenCenters;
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
    public static final boolean m126604H(double d3) {
        return d3 > 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final boolean m126605I(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final boolean m126606J(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final boolean m126607K(double d3) {
        return d3 > 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final boolean m126608L(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final boolean m126609M(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ DivIndicator m126631j0(DivIndicator divIndicator, DivAccessibility divAccessibility, Expression expression, Expression expression2, DivRoundedRectangleShape divRoundedRectangleShape, Expression expression3, Expression expression4, Expression expression5, Expression expression6, List list, DivBorder divBorder, Expression expression7, List list2, List list3, DivFocus divFocus, DivSize divSize, String str, Expression expression8, DivRoundedRectangleShape divRoundedRectangleShape2, DivRoundedRectangleShape divRoundedRectangleShape3, DivIndicatorItemPlacement divIndicatorItemPlacement, DivLayoutProvider divLayoutProvider, DivEdgeInsets divEdgeInsets, Expression expression9, DivEdgeInsets divEdgeInsets2, String str2, Expression expression10, Expression expression11, List list4, DivShape divShape, DivFixedSize divFixedSize, List list5, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list6, List list7, List list8, Expression expression12, DivVisibilityAction divVisibilityAction, List list9, DivSize divSize2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        DivAccessibility accessibility = (i3 & 1) != 0 ? divIndicator.getAccessibility() : divAccessibility;
        Expression expression13 = (i3 & 2) != 0 ? divIndicator.activeItemColor : expression;
        Expression expression14 = (i3 & 4) != 0 ? divIndicator.activeItemSize : expression2;
        DivRoundedRectangleShape divRoundedRectangleShape4 = (i3 & 8) != 0 ? divIndicator.activeShape : divRoundedRectangleShape;
        Expression alignmentHorizontal = (i3 & 16) != 0 ? divIndicator.getAlignmentHorizontal() : expression3;
        Expression alignmentVertical = (i3 & 32) != 0 ? divIndicator.getAlignmentVertical() : expression4;
        Expression alpha = (i3 & 64) != 0 ? divIndicator.getAlpha() : expression5;
        Expression expression15 = (i3 & 128) != 0 ? divIndicator.animation : expression6;
        List background = (i3 & 256) != 0 ? divIndicator.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : list;
        DivBorder border = (i3 & 512) != 0 ? divIndicator.getBorder() : divBorder;
        Expression columnSpan = (i3 & 1024) != 0 ? divIndicator.getColumnSpan() : expression7;
        List disappearActions = (i3 & C13781a.f101803n) != 0 ? divIndicator.getDisappearActions() : list2;
        List extensions = (i3 & 4096) != 0 ? divIndicator.getExtensions() : list3;
        DivFocus focus = (i3 & Segment.SIZE) != 0 ? divIndicator.getFocus() : divFocus;
        DivSize height = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divIndicator.getHeight() : divSize;
        String id = (i3 & 32768) != 0 ? divIndicator.getId() : str;
        DivSize divSize3 = height;
        Expression expression16 = (i3 & 65536) != 0 ? divIndicator.inactiveItemColor : expression8;
        DivRoundedRectangleShape divRoundedRectangleShape5 = (i3 & 131072) != 0 ? divIndicator.inactiveMinimumShape : divRoundedRectangleShape2;
        DivRoundedRectangleShape divRoundedRectangleShape6 = (i3 & 262144) != 0 ? divIndicator.inactiveShape : divRoundedRectangleShape3;
        DivIndicatorItemPlacement divIndicatorItemPlacement2 = (i3 & 524288) != 0 ? divIndicator.itemsPlacement : divIndicatorItemPlacement;
        DivLayoutProvider layoutProvider = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divIndicator.getLayoutProvider() : divLayoutProvider;
        DivEdgeInsets margins = (i3 & 2097152) != 0 ? divIndicator.getMargins() : divEdgeInsets;
        DivIndicatorItemPlacement divIndicatorItemPlacement3 = divIndicatorItemPlacement2;
        Expression expression17 = (i3 & 4194304) != 0 ? divIndicator.minimumItemSize : expression9;
        return divIndicator.m126632i0(accessibility, expression13, expression14, divRoundedRectangleShape4, alignmentHorizontal, alignmentVertical, alpha, expression15, background, border, columnSpan, disappearActions, extensions, focus, divSize3, id, expression16, divRoundedRectangleShape5, divRoundedRectangleShape6, divIndicatorItemPlacement3, layoutProvider, margins, expression17, (i3 & 8388608) != 0 ? divIndicator.getPaddings() : divEdgeInsets2, (i3 & 16777216) != 0 ? divIndicator.pagerId : str2, (i3 & 33554432) != 0 ? divIndicator.getReuseId() : expression10, (i3 & 67108864) != 0 ? divIndicator.getRowSpan() : expression11, (i3 & 134217728) != 0 ? divIndicator.getSelectedActions() : list4, (i3 & DriveFile.MODE_READ_ONLY) != 0 ? divIndicator.shape : divShape, (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? divIndicator.spaceBetweenCenters : divFixedSize, (i3 & 1073741824) != 0 ? divIndicator.getTooltips() : list5, (i3 & Integer.MIN_VALUE) != 0 ? divIndicator.getTransform() : divTransform, (i4 & 1) != 0 ? divIndicator.getTransitionChange() : divChangeTransition, (i4 & 2) != 0 ? divIndicator.getTransitionIn() : divAppearanceTransition, (i4 & 4) != 0 ? divIndicator.getTransitionOut() : divAppearanceTransition2, (i4 & 8) != 0 ? divIndicator.getTransitionTriggers() : list6, (i4 & 16) != 0 ? divIndicator.getVariableTriggers() : list7, (i4 & 32) != 0 ? divIndicator.getVariables() : list8, (i4 & 64) != 0 ? divIndicator.getVisibility() : expression12, (i4 & 128) != 0 ? divIndicator.getVisibilityAction() : divVisibilityAction, (i4 & 256) != 0 ? divIndicator.getVisibilityActions() : list9, (i4 & 512) != 0 ? divIndicator.getWidth() : divSize2);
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
        int iMo122799c;
        int iMo122799c2;
        int iMo122799c3;
        int iMo122799c4;
        int iMo122799c5;
        int iMo122799c6;
        int iMo122799c7;
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode();
        DivAccessibility accessibility = getAccessibility();
        int iMo122799c8 = 0;
        int iMo122799c9 = iHashCode + (accessibility != null ? accessibility.mo122799c() : 0) + this.activeItemColor.hashCode() + this.activeItemSize.hashCode();
        DivRoundedRectangleShape divRoundedRectangleShape = this.activeShape;
        int iMo122799c10 = iMo122799c9 + (divRoundedRectangleShape != null ? divRoundedRectangleShape.mo122799c() : 0);
        Expression alignmentHorizontal = getAlignmentHorizontal();
        int iHashCode2 = iMo122799c10 + (alignmentHorizontal != null ? alignmentHorizontal.hashCode() : 0);
        Expression alignmentVertical = getAlignmentVertical();
        int iHashCode3 = iHashCode2 + (alignmentVertical != null ? alignmentVertical.hashCode() : 0) + getAlpha().hashCode() + this.animation.hashCode();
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
        int iMo122799c11 = i3 + (border != null ? border.mo122799c() : 0);
        Expression columnSpan = getColumnSpan();
        int iHashCode4 = iMo122799c11 + (columnSpan != null ? columnSpan.hashCode() : 0);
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
        int i4 = iHashCode4 + iMo122799c2;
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
        int i5 = i4 + iMo122799c3;
        DivFocus focus = getFocus();
        int iMo122799c12 = i5 + (focus != null ? focus.mo122799c() : 0) + getHeight().mo122799c();
        String id = getId();
        int iHashCode5 = iMo122799c12 + (id != null ? id.hashCode() : 0) + this.inactiveItemColor.hashCode();
        DivRoundedRectangleShape divRoundedRectangleShape2 = this.inactiveMinimumShape;
        int iMo122799c13 = iHashCode5 + (divRoundedRectangleShape2 != null ? divRoundedRectangleShape2.mo122799c() : 0);
        DivRoundedRectangleShape divRoundedRectangleShape3 = this.inactiveShape;
        int iMo122799c14 = iMo122799c13 + (divRoundedRectangleShape3 != null ? divRoundedRectangleShape3.mo122799c() : 0);
        DivIndicatorItemPlacement divIndicatorItemPlacement = this.itemsPlacement;
        int iMo122799c15 = iMo122799c14 + (divIndicatorItemPlacement != null ? divIndicatorItemPlacement.mo122799c() : 0);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        int iMo122799c16 = iMo122799c15 + (layoutProvider != null ? layoutProvider.mo122799c() : 0);
        DivEdgeInsets margins = getMargins();
        int iMo122799c17 = iMo122799c16 + (margins != null ? margins.mo122799c() : 0) + this.minimumItemSize.hashCode();
        DivEdgeInsets paddings = getPaddings();
        int iMo122799c18 = iMo122799c17 + (paddings != null ? paddings.mo122799c() : 0);
        String str = this.pagerId;
        int iHashCode6 = iMo122799c18 + (str != null ? str.hashCode() : 0);
        Expression reuseId = getReuseId();
        int iHashCode7 = iHashCode6 + (reuseId != null ? reuseId.hashCode() : 0);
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
        int iMo122799c19 = iHashCode8 + iMo122799c4 + this.shape.mo122799c() + this.spaceBetweenCenters.mo122799c();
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
        int i6 = iMo122799c19 + iMo122799c5;
        DivTransform transform = getTransform();
        int iMo122799c20 = i6 + (transform != null ? transform.mo122799c() : 0);
        DivChangeTransition transitionChange = getTransitionChange();
        int iMo122799c21 = iMo122799c20 + (transitionChange != null ? transitionChange.mo122799c() : 0);
        DivAppearanceTransition transitionIn = getTransitionIn();
        int iMo122799c22 = iMo122799c21 + (transitionIn != null ? transitionIn.mo122799c() : 0);
        DivAppearanceTransition transitionOut = getTransitionOut();
        int iMo122799c23 = iMo122799c22 + (transitionOut != null ? transitionOut.mo122799c() : 0);
        List transitionTriggers = getTransitionTriggers();
        int iHashCode9 = iMo122799c23 + (transitionTriggers != null ? transitionTriggers.hashCode() : 0);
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
        int i7 = iHashCode9 + iMo122799c6;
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
        int iHashCode10 = i7 + iMo122799c7 + getVisibility().hashCode();
        DivVisibilityAction visibilityAction = getVisibilityAction();
        int iMo122799c24 = iHashCode10 + (visibilityAction != null ? visibilityAction.mo122799c() : 0);
        List visibilityActions = getVisibilityActions();
        if (visibilityActions != null) {
            Iterator it8 = visibilityActions.iterator();
            while (it8.hasNext()) {
                iMo122799c8 += ((DivVisibilityAction) it8.next()).mo122799c();
            }
        }
        int iMo122799c25 = iMo122799c24 + iMo122799c8 + getWidth().mo122799c();
        this._hash = Integer.valueOf(iMo122799c25);
        return iMo122799c25;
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
    public DivIndicator m126632i0(DivAccessibility accessibility, Expression activeItemColor, Expression activeItemSize, DivRoundedRectangleShape activeShape, Expression alignmentHorizontal, Expression alignmentVertical, Expression alpha, Expression animation, List background, DivBorder border, Expression columnSpan, List disappearActions, List extensions, DivFocus focus, DivSize height, String id, Expression inactiveItemColor, DivRoundedRectangleShape inactiveMinimumShape, DivRoundedRectangleShape inactiveShape, DivIndicatorItemPlacement itemsPlacement, DivLayoutProvider layoutProvider, DivEdgeInsets margins, Expression minimumItemSize, DivEdgeInsets paddings, String pagerId, Expression reuseId, Expression rowSpan, List selectedActions, DivShape shape, DivFixedSize spaceBetweenCenters, List tooltips, DivTransform transform, DivChangeTransition transitionChange, DivAppearanceTransition transitionIn, DivAppearanceTransition transitionOut, List transitionTriggers, List variableTriggers, List variables, Expression visibility, DivVisibilityAction visibilityAction, List visibilityActions, DivSize width) {
        Intrinsics.m151744j(activeItemColor, "activeItemColor");
        Intrinsics.m151744j(activeItemSize, "activeItemSize");
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(animation, "animation");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(inactiveItemColor, "inactiveItemColor");
        Intrinsics.m151744j(minimumItemSize, "minimumItemSize");
        Intrinsics.m151744j(shape, "shape");
        Intrinsics.m151744j(spaceBetweenCenters, "spaceBetweenCenters");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        return new DivIndicator(accessibility, activeItemColor, activeItemSize, activeShape, alignmentHorizontal, alignmentVertical, alpha, animation, background, border, columnSpan, disappearActions, extensions, focus, height, id, inactiveItemColor, inactiveMinimumShape, inactiveShape, itemsPlacement, layoutProvider, margins, minimumItemSize, paddings, pagerId, reuseId, rowSpan, selectedActions, shape, spaceBetweenCenters, tooltips, transform, transitionChange, transitionIn, transitionOut, transitionTriggers, variableTriggers, variables, visibility, visibilityAction, visibilityActions, width);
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
    public /* synthetic */ int m126634l0() {
        return AbstractC28160c.m168074a(this);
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
        JsonParserKt.m123403j(jSONObject, "active_item_color", this.activeItemColor, ParsingConvertersKt.m123464b());
        JsonParserKt.m123402i(jSONObject, "active_item_size", this.activeItemSize);
        DivRoundedRectangleShape divRoundedRectangleShape = this.activeShape;
        if (divRoundedRectangleShape != null) {
            jSONObject.put("active_shape", divRoundedRectangleShape.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, "alignment_horizontal", getAlignmentHorizontal(), new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivIndicator$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "alignment_vertical", getAlignmentVertical(), new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivIndicator$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonParserKt.m123402i(jSONObject, "alpha", getAlpha());
        JsonParserKt.m123403j(jSONObject, "animation", this.animation, new Function1<Animation, String>() { // from class: com.yandex.div2.DivIndicator$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivIndicator.Animation v2) {
                Intrinsics.m151744j(v2, "v");
                return DivIndicator.Animation.INSTANCE.m126639b(v2);
            }
        });
        JsonParserKt.m123399f(jSONObject, C23480G2.f163257g, getIo.appmetrica.analytics.impl.G2.g java.lang.String());
        DivBorder border = getBorder();
        if (border != null) {
            jSONObject.put("border", border.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "column_span", getColumnSpan());
        JsonParserKt.m123399f(jSONObject, "disappear_actions", getDisappearActions());
        JsonParserKt.m123399f(jSONObject, "extensions", getExtensions());
        DivFocus focus = getFocus();
        if (focus != null) {
            jSONObject.put("focus", focus.mo124139u());
        }
        DivSize height = getHeight();
        if (height != null) {
            jSONObject.put("height", height.mo124139u());
        }
        JsonParserKt.m123401h(jSONObject, "id", getId(), null, 4, null);
        JsonParserKt.m123403j(jSONObject, "inactive_item_color", this.inactiveItemColor, ParsingConvertersKt.m123464b());
        DivRoundedRectangleShape divRoundedRectangleShape2 = this.inactiveMinimumShape;
        if (divRoundedRectangleShape2 != null) {
            jSONObject.put("inactive_minimum_shape", divRoundedRectangleShape2.mo124139u());
        }
        DivRoundedRectangleShape divRoundedRectangleShape3 = this.inactiveShape;
        if (divRoundedRectangleShape3 != null) {
            jSONObject.put("inactive_shape", divRoundedRectangleShape3.mo124139u());
        }
        DivIndicatorItemPlacement divIndicatorItemPlacement = this.itemsPlacement;
        if (divIndicatorItemPlacement != null) {
            jSONObject.put("items_placement", divIndicatorItemPlacement.mo124139u());
        }
        DivLayoutProvider layoutProvider = getLayoutProvider();
        if (layoutProvider != null) {
            jSONObject.put("layout_provider", layoutProvider.mo124139u());
        }
        DivEdgeInsets margins = getMargins();
        if (margins != null) {
            jSONObject.put("margins", margins.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "minimum_item_size", this.minimumItemSize);
        DivEdgeInsets paddings = getPaddings();
        if (paddings != null) {
            jSONObject.put("paddings", paddings.mo124139u());
        }
        JsonParserKt.m123401h(jSONObject, "pager_id", this.pagerId, null, 4, null);
        JsonParserKt.m123402i(jSONObject, "reuse_id", getReuseId());
        JsonParserKt.m123402i(jSONObject, "row_span", getRowSpan());
        JsonParserKt.m123399f(jSONObject, "selected_actions", getSelectedActions());
        DivShape divShape = this.shape;
        if (divShape != null) {
            jSONObject.put("shape", divShape.mo124139u());
        }
        DivFixedSize divFixedSize = this.spaceBetweenCenters;
        if (divFixedSize != null) {
            jSONObject.put("space_between_centers", divFixedSize.mo124139u());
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
        JsonParserKt.m123400g(jSONObject, "transition_triggers", getTransitionTriggers(), new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivIndicator$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "indicator", null, 4, null);
        JsonParserKt.m123399f(jSONObject, "variable_triggers", getVariableTriggers());
        JsonParserKt.m123399f(jSONObject, "variables", getVariables());
        JsonParserKt.m123403j(jSONObject, "visibility", getVisibility(), new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivIndicator$writeToJSON$5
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
