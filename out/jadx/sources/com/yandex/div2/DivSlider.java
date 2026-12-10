package com.yandex.div2;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.Command;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bW\b\u0016\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006¦\u0001§\u0001¨\u0001Bó\u0004\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006\u0012\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010 \u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\r\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\r\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u00101\u001a\u00020,\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010,\u0012\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\r\u0012\u0006\u00108\u001a\u00020,\u0012\u0006\u00109\u001a\u00020,\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010>\u0012\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\r\u0012\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\r\u0012\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\r\u0012\u000e\b\u0002\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u0006\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I\u0012\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\r\u0012\b\b\u0002\u0010L\u001a\u00020\u001a¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJÿ\u0004\u0010U\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00062\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010 2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\r2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00062\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u00101\u001a\u00020,2\n\b\u0002\u00102\u001a\u0004\u0018\u00010.2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00104\u001a\u0004\u0018\u00010,2\n\b\u0002\u00105\u001a\u0004\u0018\u00010,2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\r2\b\b\u0002\u00108\u001a\u00020,2\b\b\u0002\u00109\u001a\u00020,2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010>2\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\r2\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\r2\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\r2\u000e\b\u0002\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00062\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\r2\b\b\u0002\u0010L\u001a\u00020\u001aH\u0016¢\u0006\u0004\bU\u0010VR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010\\\u001a\u0004\b_\u0010^R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010\\\u001a\u0004\bW\u0010^R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\b[\u0010cR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bh\u0010\\\u001a\u0004\bd\u0010^R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010b\u001a\u0004\bj\u0010cR\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010b\u001a\u0004\bl\u0010cR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010q\u001a\u0004\br\u0010sR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\bi\u0010~R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010\\R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\\R\u001d\u0010$\u001a\u0004\u0018\u00010 8\u0016X\u0096\u0004¢\u0006\r\n\u0004\bl\u0010}\u001a\u0005\b\u0080\u0001\u0010~R\u001c\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010bR\"\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010\\\u001a\u0004\bm\u0010^R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010\\\u001a\u0004\bk\u0010^R\u0016\u0010)\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010XR$\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010b\u001a\u0005\b\u0081\u0001\u0010cR\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bz\u0010\u0083\u0001R\u0017\u00100\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010uR\u0016\u00101\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0082\u0001R\u0017\u00102\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bf\u0010\u0083\u0001R\u0017\u00103\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010uR\u0018\u00104\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0082\u0001R\u0018\u00105\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0082\u0001R#\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0089\u0001\u0010b\u001a\u0004\bt\u0010cR\u0016\u00108\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0082\u0001R\u0016\u00109\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0082\u0001R\u001f\u0010;\u001a\u0004\u0018\u00010:8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b`\u0010\u008e\u0001R\u001f\u0010=\u001a\u0004\u0018\u00010<8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0005\b|\u0010\u0091\u0001R \u0010?\u001a\u0004\u0018\u00010>8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0085\u0001\u0010\u0094\u0001R\u001f\u0010@\u001a\u0004\u0018\u00010>8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u0093\u0001\u001a\u0005\bx\u0010\u0094\u0001R#\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0096\u0001\u0010b\u001a\u0004\b\u007f\u0010cR$\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010b\u001a\u0005\b\u0098\u0001\u0010cR#\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0099\u0001\u0010b\u001a\u0004\bh\u0010cR\"\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00068\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\\\u001a\u0005\b\u009b\u0001\u0010^R \u0010J\u001a\u0004\u0018\u00010I8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u0084\u0001\u0010\u009e\u0001R#\u0010K\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u009f\u0001\u0010b\u001a\u0004\ba\u0010cR\u001c\u0010L\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b \u0001\u0010q\u001a\u0005\b¡\u0001\u0010sR\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010O8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001¨\u0006©\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivSlider;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "alignmentVertical", "", "alpha", "", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivBorder;", "border", "", "columnSpan", "Lcom/yandex/div2/DivDisappearAction;", "disappearActions", "Lcom/yandex/div2/DivExtension;", "extensions", "Lcom/yandex/div2/DivFocus;", "focus", "Lcom/yandex/div2/DivSize;", "height", "", "id", "Lcom/yandex/div2/DivLayoutProvider;", "layoutProvider", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "maxValue", "minValue", "paddings", "Lcom/yandex/div2/DivSlider$Range;", "ranges", "reuseId", "rowSpan", "secondaryValueAccessibility", "Lcom/yandex/div2/DivAction;", "selectedActions", "Lcom/yandex/div2/DivDrawable;", "thumbSecondaryStyle", "Lcom/yandex/div2/DivSlider$TextStyle;", "thumbSecondaryTextStyle", "thumbSecondaryValueVariable", "thumbStyle", "thumbTextStyle", "thumbValueVariable", "tickMarkActiveStyle", "tickMarkInactiveStyle", "Lcom/yandex/div2/DivTooltip;", "tooltips", "trackActiveStyle", "trackInactiveStyle", "Lcom/yandex/div2/DivTransform;", "transform", "Lcom/yandex/div2/DivChangeTransition;", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransition;", "transitionIn", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", "Lcom/yandex/div2/DivTrigger;", "variableTriggers", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div2/DivVisibility;", "visibility", "Lcom/yandex/div2/DivVisibilityAction;", "visibilityAction", "visibilityActions", "width", "<init>", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAccessibility;Ljava/util/List;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivSlider$TextStyle;Ljava/lang/String;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivSlider$TextStyle;Ljava/lang/String;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivDrawable;Ljava/util/List;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "W", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAccessibility;Ljava/util/List;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivSlider$TextStyle;Ljava/lang/String;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivSlider$TextStyle;Ljava/lang/String;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivDrawable;Ljava/util/List;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivSlider;", "a", "Lcom/yandex/div2/DivAccessibility;", "t", "()Lcom/yandex/div2/DivAccessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/json/expressions/Expression;", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "Lcom/yandex/div2/DivBorder;", "A", "()Lcom/yandex/div2/DivBorder;", "g", "h", "o", "i", CampaignEx.JSON_KEY_AD_Q, "j", "Lcom/yandex/div2/DivFocus;", "s", "()Lcom/yandex/div2/DivFocus;", "Lcom/yandex/div2/DivSize;", "getHeight", "()Lcom/yandex/div2/DivSize;", "l", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "m", "Lcom/yandex/div2/DivLayoutProvider;", "x", "()Lcom/yandex/div2/DivLayoutProvider;", C13832nb.f102296q, "Lcom/yandex/div2/DivEdgeInsets;", "()Lcom/yandex/div2/DivEdgeInsets;", TtmlNode.TAG_P, "v", "w", "Lcom/yandex/div2/DivDrawable;", "Lcom/yandex/div2/DivSlider$TextStyle;", "y", "z", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "Lcom/yandex/div2/DivTransform;", "()Lcom/yandex/div2/DivTransform;", "I", "Lcom/yandex/div2/DivChangeTransition;", "()Lcom/yandex/div2/DivChangeTransition;", "J", "Lcom/yandex/div2/DivAppearanceTransition;", "()Lcom/yandex/div2/DivAppearanceTransition;", "K", "L", "M", "Y", "N", "O", "getVisibility", "P", "Lcom/yandex/div2/DivVisibilityAction;", "()Lcom/yandex/div2/DivVisibilityAction;", "Q", "R", "getWidth", "S", "Ljava/lang/Integer;", "_hash", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Companion", Command.HTTP_HEADER_RANGE, "TextStyle", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivSlider implements JSONSerializable, Hashable, DivBase {

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: U */
    private static final Expression f142008U;

    /* JADX INFO: renamed from: V */
    private static final DivSize.WrapContent f142009V;

    /* JADX INFO: renamed from: W */
    private static final Expression f142010W;

    /* JADX INFO: renamed from: X */
    private static final Expression f142011X;

    /* JADX INFO: renamed from: Y */
    private static final Expression f142012Y;

    /* JADX INFO: renamed from: Z */
    private static final DivSize.MatchParent f142013Z;

    /* JADX INFO: renamed from: a0 */
    private static final TypeHelper f142014a0;

    /* JADX INFO: renamed from: b0 */
    private static final TypeHelper f142015b0;

    /* JADX INFO: renamed from: c0 */
    private static final TypeHelper f142016c0;

    /* JADX INFO: renamed from: d0 */
    private static final ValueValidator f142017d0;

    /* JADX INFO: renamed from: e0 */
    private static final ValueValidator f142018e0;

    /* JADX INFO: renamed from: f0 */
    private static final ValueValidator f142019f0;

    /* JADX INFO: renamed from: g0 */
    private static final ListValidator f142020g0;

    /* JADX INFO: renamed from: h0 */
    private static final Function2 f142021h0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final TextStyle thumbTextStyle;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final String thumbValueVariable;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final DivDrawable tickMarkActiveStyle;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final DivDrawable tickMarkInactiveStyle;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final List tooltips;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final DivDrawable trackActiveStyle;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final DivDrawable trackInactiveStyle;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final DivTransform transform;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final DivChangeTransition transitionChange;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionIn;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionOut;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final List transitionTriggers;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final List variableTriggers;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final List variables;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final Expression visibility;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final DivVisibilityAction visibilityAction;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final List visibilityActions;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final DivSize width;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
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
    private final List extensions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DivFocus focus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final DivSize height;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final DivLayoutProvider layoutProvider;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DivEdgeInsets margins;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Expression maxValue;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Expression minValue;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DivEdgeInsets paddings;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final List ranges;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Expression reuseId;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Expression rowSpan;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final DivAccessibility secondaryValueAccessibility;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final List selectedActions;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final DivDrawable thumbSecondaryStyle;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final TextStyle thumbSecondaryTextStyle;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final String thumbSecondaryValueVariable;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final DivDrawable thumbStyle;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u000eR\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, m150671d2 = {"Lcom/yandex/div2/DivSlider$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivSlider;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSlider;", "Lcom/yandex/div/json/expressions/Expression;", "", "ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "COLUMN_SPAN_VALIDATOR", "Lcom/yandex/div2/DivSize$WrapContent;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "MAX_VALUE_DEFAULT_VALUE", "MIN_VALUE_DEFAULT_VALUE", "ROW_SPAN_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div2/DivTransitionTrigger;", "TRANSITION_TRIGGERS_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "TYPE_HELPER_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentVertical;", "TYPE_HELPER_ALIGNMENT_VERTICAL", "Lcom/yandex/div2/DivVisibility;", "TYPE_HELPER_VISIBILITY", "VISIBILITY_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "WIDTH_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivSlider m128202a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivAccessibility.Companion companion = DivAccessibility.INSTANCE;
            DivAccessibility divAccessibility = (DivAccessibility) JsonParser.m123345C(json, "accessibility", companion.m124609b(), logger, env);
            Expression expressionM123355M = JsonParser.m123355M(json, "alignment_horizontal", DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, DivSlider.f142014a0);
            Expression expressionM123355M2 = JsonParser.m123355M(json, "alignment_vertical", DivAlignmentVertical.INSTANCE.m124794a(), logger, env, DivSlider.f142015b0);
            Expression expressionM123354L = JsonParser.m123354L(json, "alpha", ParsingConvertersKt.m123465c(), DivSlider.f142017d0, logger, env, DivSlider.f142008U, TypeHelpersKt.f135654d);
            if (expressionM123354L == null) {
                expressionM123354L = DivSlider.f142008U;
            }
            Expression expression = expressionM123354L;
            List listM123362T = JsonParser.m123362T(json, C23480G2.f163257g, DivBackground.INSTANCE.m124916b(), logger, env);
            DivBorder divBorder = (DivBorder) JsonParser.m123345C(json, "border", DivBorder.INSTANCE.m124987b(), logger, env);
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivSlider.f142018e0;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Expression expressionM123353K = JsonParser.m123353K(json, "column_span", function1M123466d, valueValidator, logger, env, typeHelper);
            List listM123362T2 = JsonParser.m123362T(json, "disappear_actions", DivDisappearAction.INSTANCE.m125563b(), logger, env);
            List listM123362T3 = JsonParser.m123362T(json, "extensions", DivExtension.INSTANCE.m125703b(), logger, env);
            DivFocus divFocus = (DivFocus) JsonParser.m123345C(json, "focus", DivFocus.INSTANCE.m125877b(), logger, env);
            DivSize.Companion companion2 = DivSize.INSTANCE;
            DivSize divSize = (DivSize) JsonParser.m123345C(json, "height", companion2.m128100b(), logger, env);
            if (divSize == null) {
                divSize = DivSlider.f142009V;
            }
            DivSize divSize2 = divSize;
            Intrinsics.m151743i(divSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
            String str = (String) JsonParser.m123347E(json, "id", logger, env);
            DivLayoutProvider divLayoutProvider = (DivLayoutProvider) JsonParser.m123345C(json, "layout_provider", DivLayoutProvider.INSTANCE.m127068b(), logger, env);
            DivEdgeInsets.Companion companion3 = DivEdgeInsets.INSTANCE;
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", companion3.m125648b(), logger, env);
            Expression expressionM123356N = JsonParser.m123356N(json, "max_value", ParsingConvertersKt.m123466d(), logger, env, DivSlider.f142010W, typeHelper);
            if (expressionM123356N == null) {
                expressionM123356N = DivSlider.f142010W;
            }
            Expression expression2 = expressionM123356N;
            Expression expressionM123356N2 = JsonParser.m123356N(json, "min_value", ParsingConvertersKt.m123466d(), logger, env, DivSlider.f142011X, typeHelper);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivSlider.f142011X;
            }
            Expression expression3 = expressionM123356N2;
            DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", companion3.m125648b(), logger, env);
            List listM123362T4 = JsonParser.m123362T(json, "ranges", Range.INSTANCE.m128209b(), logger, env);
            Expression expressionM123352J = JsonParser.m123352J(json, "reuse_id", logger, env, TypeHelpersKt.f135653c);
            Expression expressionM123353K2 = JsonParser.m123353K(json, "row_span", ParsingConvertersKt.m123466d(), DivSlider.f142019f0, logger, env, typeHelper);
            DivAccessibility divAccessibility2 = (DivAccessibility) JsonParser.m123345C(json, "secondary_value_accessibility", companion.m124609b(), logger, env);
            List listM123362T5 = JsonParser.m123362T(json, "selected_actions", DivAction.INSTANCE.m124647b(), logger, env);
            DivDrawable.Companion companion4 = DivDrawable.INSTANCE;
            DivDrawable divDrawable = (DivDrawable) JsonParser.m123345C(json, "thumb_secondary_style", companion4.m125610b(), logger, env);
            TextStyle.Companion companion5 = TextStyle.INSTANCE;
            TextStyle textStyle = (TextStyle) JsonParser.m123345C(json, "thumb_secondary_text_style", companion5.m128224b(), logger, env);
            String str2 = (String) JsonParser.m123347E(json, "thumb_secondary_value_variable", logger, env);
            Object objM123381s = JsonParser.m123381s(json, "thumb_style", companion4.m125610b(), logger, env);
            Intrinsics.m151743i(objM123381s, "read(json, \"thumb_style\"…ble.CREATOR, logger, env)");
            DivDrawable divDrawable2 = (DivDrawable) objM123381s;
            TextStyle textStyle2 = (TextStyle) JsonParser.m123345C(json, "thumb_text_style", companion5.m128224b(), logger, env);
            String str3 = (String) JsonParser.m123347E(json, "thumb_value_variable", logger, env);
            DivDrawable divDrawable3 = (DivDrawable) JsonParser.m123345C(json, "tick_mark_active_style", companion4.m125610b(), logger, env);
            DivDrawable divDrawable4 = (DivDrawable) JsonParser.m123345C(json, "tick_mark_inactive_style", companion4.m125610b(), logger, env);
            List listM123362T6 = JsonParser.m123362T(json, "tooltips", DivTooltip.INSTANCE.m129346b(), logger, env);
            Object objM123381s2 = JsonParser.m123381s(json, "track_active_style", companion4.m125610b(), logger, env);
            Intrinsics.m151743i(objM123381s2, "read(json, \"track_active…ble.CREATOR, logger, env)");
            DivDrawable divDrawable5 = (DivDrawable) objM123381s2;
            Object objM123381s3 = JsonParser.m123381s(json, "track_inactive_style", companion4.m125610b(), logger, env);
            Intrinsics.m151743i(objM123381s3, "read(json, \"track_inacti…ble.CREATOR, logger, env)");
            DivDrawable divDrawable6 = (DivDrawable) objM123381s3;
            DivTransform divTransform = (DivTransform) JsonParser.m123345C(json, "transform", DivTransform.INSTANCE.m129380b(), logger, env);
            DivChangeTransition divChangeTransition = (DivChangeTransition) JsonParser.m123345C(json, "transition_change", DivChangeTransition.INSTANCE.m125061b(), logger, env);
            DivAppearanceTransition.Companion companion6 = DivAppearanceTransition.INSTANCE;
            DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_in", companion6.m124879b(), logger, env);
            DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_out", companion6.m124879b(), logger, env);
            List listM123359Q = JsonParser.m123359Q(json, "transition_triggers", DivTransitionTrigger.INSTANCE.m129400a(), DivSlider.f142020g0, logger, env);
            List listM123362T7 = JsonParser.m123362T(json, "variable_triggers", DivTrigger.INSTANCE.m129410b(), logger, env);
            List listM123362T8 = JsonParser.m123362T(json, "variables", DivVariable.INSTANCE.m129469b(), logger, env);
            Expression expressionM123356N3 = JsonParser.m123356N(json, "visibility", DivVisibility.INSTANCE.m129679a(), logger, env, DivSlider.f142012Y, DivSlider.f142016c0);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivSlider.f142012Y;
            }
            DivVisibilityAction.Companion companion7 = DivVisibilityAction.INSTANCE;
            DivVisibilityAction divVisibilityAction = (DivVisibilityAction) JsonParser.m123345C(json, "visibility_action", companion7.m129697b(), logger, env);
            List listM123362T9 = JsonParser.m123362T(json, "visibility_actions", companion7.m129697b(), logger, env);
            DivSize divSize3 = (DivSize) JsonParser.m123345C(json, "width", companion2.m128100b(), logger, env);
            if (divSize3 == null) {
                divSize3 = DivSlider.f142013Z;
            }
            Intrinsics.m151743i(divSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
            return new DivSlider(divAccessibility, expressionM123355M, expressionM123355M2, expression, listM123362T, divBorder, expressionM123353K, listM123362T2, listM123362T3, divFocus, divSize2, str, divLayoutProvider, divEdgeInsets, expression2, expression3, divEdgeInsets2, listM123362T4, expressionM123352J, expressionM123353K2, divAccessibility2, listM123362T5, divDrawable, textStyle, str2, divDrawable2, textStyle2, str3, divDrawable3, divDrawable4, listM123362T6, divDrawable5, divDrawable6, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123359Q, listM123362T7, listM123362T8, expressionM123356N3, divVisibilityAction, listM123362T9, divSize3);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fBQ\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, m150671d2 = {"Lcom/yandex/div2/DivSlider$Range;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", TtmlNode.END, "Lcom/yandex/div2/DivEdgeInsets;", "margins", "start", "Lcom/yandex/div2/DivDrawable;", "trackActiveStyle", "trackInactiveStyle", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivDrawable;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivEdgeInsets;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivDrawable;", "e", "f", "Ljava/lang/Integer;", "_hash", "g", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class Range implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: h */
        private static final Function2 f142072h = new Function2<ParsingEnvironment, JSONObject, Range>() { // from class: com.yandex.div2.DivSlider$Range$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSlider.Range invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivSlider.Range.INSTANCE.m128208a(env, it);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Expression end;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final DivEdgeInsets margins;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Expression start;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final DivDrawable trackActiveStyle;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final DivDrawable trackInactiveStyle;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivSlider$Range$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivSlider$Range;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSlider$Range;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Range m128208a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                Function1 function1M123466d = ParsingConvertersKt.m123466d();
                TypeHelper typeHelper = TypeHelpersKt.f135652b;
                Expression expressionM123355M = JsonParser.m123355M(json, TtmlNode.END, function1M123466d, logger, env, typeHelper);
                DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", DivEdgeInsets.INSTANCE.m125648b(), logger, env);
                Expression expressionM123355M2 = JsonParser.m123355M(json, "start", ParsingConvertersKt.m123466d(), logger, env, typeHelper);
                DivDrawable.Companion companion = DivDrawable.INSTANCE;
                return new Range(expressionM123355M, divEdgeInsets, expressionM123355M2, (DivDrawable) JsonParser.m123345C(json, "track_active_style", companion.m125610b(), logger, env), (DivDrawable) JsonParser.m123345C(json, "track_inactive_style", companion.m125610b(), logger, env));
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m128209b() {
                return Range.f142072h;
            }
        }

        public Range(Expression expression, DivEdgeInsets divEdgeInsets, Expression expression2, DivDrawable divDrawable, DivDrawable divDrawable2) {
            this.end = expression;
            this.margins = divEdgeInsets;
            this.start = expression2;
            this.trackActiveStyle = divDrawable;
            this.trackInactiveStyle = divDrawable2;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode();
            Expression expression = this.end;
            int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0);
            DivEdgeInsets divEdgeInsets = this.margins;
            int iMo122799c = iHashCode2 + (divEdgeInsets != null ? divEdgeInsets.mo122799c() : 0);
            Expression expression2 = this.start;
            int iHashCode3 = iMo122799c + (expression2 != null ? expression2.hashCode() : 0);
            DivDrawable divDrawable = this.trackActiveStyle;
            int iMo122799c2 = iHashCode3 + (divDrawable != null ? divDrawable.mo122799c() : 0);
            DivDrawable divDrawable2 = this.trackInactiveStyle;
            int iMo122799c3 = iMo122799c2 + (divDrawable2 != null ? divDrawable2.mo122799c() : 0);
            this._hash = Integer.valueOf(iMo122799c3);
            return iMo122799c3;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonParserKt.m123402i(jSONObject, TtmlNode.END, this.end);
            DivEdgeInsets divEdgeInsets = this.margins;
            if (divEdgeInsets != null) {
                jSONObject.put("margins", divEdgeInsets.mo124139u());
            }
            JsonParserKt.m123402i(jSONObject, "start", this.start);
            DivDrawable divDrawable = this.trackActiveStyle;
            if (divDrawable != null) {
                jSONObject.put("track_active_style", divDrawable.mo124139u());
            }
            DivDrawable divDrawable2 = this.trackInactiveStyle;
            if (divDrawable2 != null) {
                jSONObject.put("track_inactive_style", divDrawable2.mo124139u());
            }
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001!Be\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, m150671d2 = {"Lcom/yandex/div2/DivSlider$TextStyle;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "fontWeightValue", "Lcom/yandex/div2/DivPoint;", "offset", "", "textColor", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivPoint;Lcom/yandex/div/json/expressions/Expression;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Lcom/yandex/div2/DivPoint;", "f", "g", "Ljava/lang/Integer;", "_hash", "h", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class TextStyle implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: i */
        private static final Expression f142081i;

        /* JADX INFO: renamed from: j */
        private static final Expression f142082j;

        /* JADX INFO: renamed from: k */
        private static final Expression f142083k;

        /* JADX INFO: renamed from: l */
        private static final TypeHelper f142084l;

        /* JADX INFO: renamed from: m */
        private static final TypeHelper f142085m;

        /* JADX INFO: renamed from: n */
        private static final ValueValidator f142086n;

        /* JADX INFO: renamed from: o */
        private static final ValueValidator f142087o;

        /* JADX INFO: renamed from: p */
        private static final Function2 f142088p;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Expression fontSize;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Expression fontSizeUnit;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Expression fontWeight;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Expression fontWeightValue;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final DivPoint offset;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Expression textColor;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006!"}, m150671d2 = {"Lcom/yandex/div2/DivSlider$TextStyle$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivSlider$TextStyle;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSlider$TextStyle;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivSizeUnit;", "FONT_SIZE_UNIT_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "FONT_SIZE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "Lcom/yandex/div2/DivFontWeight;", "FONT_WEIGHT_DEFAULT_VALUE", "FONT_WEIGHT_VALUE_VALIDATOR", "", "TEXT_COLOR_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_FONT_SIZE_UNIT", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_FONT_WEIGHT", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final TextStyle m128223a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                Function1 function1M123466d = ParsingConvertersKt.m123466d();
                ValueValidator valueValidator = TextStyle.f142086n;
                TypeHelper typeHelper = TypeHelpersKt.f135652b;
                Expression expressionM123384v = JsonParser.m123384v(json, "font_size", function1M123466d, valueValidator, logger, env, typeHelper);
                Intrinsics.m151743i(expressionM123384v, "readExpression(json, \"fo…er, env, TYPE_HELPER_INT)");
                Expression expressionM123356N = JsonParser.m123356N(json, "font_size_unit", DivSizeUnit.INSTANCE.m128119a(), logger, env, TextStyle.f142081i, TextStyle.f142084l);
                if (expressionM123356N == null) {
                    expressionM123356N = TextStyle.f142081i;
                }
                Expression expression = expressionM123356N;
                Expression expressionM123356N2 = JsonParser.m123356N(json, "font_weight", DivFontWeight.INSTANCE.m125904a(), logger, env, TextStyle.f142082j, TextStyle.f142085m);
                if (expressionM123356N2 == null) {
                    expressionM123356N2 = TextStyle.f142082j;
                }
                Expression expression2 = expressionM123356N2;
                Expression expressionM123353K = JsonParser.m123353K(json, "font_weight_value", ParsingConvertersKt.m123466d(), TextStyle.f142087o, logger, env, typeHelper);
                DivPoint divPoint = (DivPoint) JsonParser.m123345C(json, "offset", DivPoint.INSTANCE.m127535b(), logger, env);
                Expression expressionM123356N3 = JsonParser.m123356N(json, "text_color", ParsingConvertersKt.m123467e(), logger, env, TextStyle.f142083k, TypeHelpersKt.f135656f);
                if (expressionM123356N3 == null) {
                    expressionM123356N3 = TextStyle.f142083k;
                }
                return new TextStyle(expressionM123384v, expression, expression2, expressionM123353K, divPoint, expressionM123356N3);
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m128224b() {
                return TextStyle.f142088p;
            }
        }

        static {
            Expression.Companion companion = Expression.INSTANCE;
            f142081i = companion.m124188a(DivSizeUnit.SP);
            f142082j = companion.m124188a(DivFontWeight.REGULAR);
            f142083k = companion.m124188a(-16777216);
            TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
            f142084l = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSlider$TextStyle$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivSizeUnit);
                }
            });
            f142085m = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSlider$TextStyle$Companion$TYPE_HELPER_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f142086n = new ValueValidator() { // from class: com.yandex.div2.dd
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivSlider.TextStyle.m128213d(((Long) obj).longValue());
                }
            };
            f142087o = new ValueValidator() { // from class: com.yandex.div2.ed
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivSlider.TextStyle.m128214e(((Long) obj).longValue());
                }
            };
            f142088p = new Function2<ParsingEnvironment, JSONObject, TextStyle>() { // from class: com.yandex.div2.DivSlider$TextStyle$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivSlider.TextStyle invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return DivSlider.TextStyle.INSTANCE.m128223a(env, it);
                }
            };
        }

        public TextStyle(Expression fontSize, Expression fontSizeUnit, Expression fontWeight, Expression expression, DivPoint divPoint, Expression textColor) {
            Intrinsics.m151744j(fontSize, "fontSize");
            Intrinsics.m151744j(fontSizeUnit, "fontSizeUnit");
            Intrinsics.m151744j(fontWeight, "fontWeight");
            Intrinsics.m151744j(textColor, "textColor");
            this.fontSize = fontSize;
            this.fontSizeUnit = fontSizeUnit;
            this.fontWeight = fontWeight;
            this.fontWeightValue = expression;
            this.offset = divPoint;
            this.textColor = textColor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final boolean m128213d(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final boolean m128214e(long j3) {
            return j3 > 0;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.fontSize.hashCode() + this.fontSizeUnit.hashCode() + this.fontWeight.hashCode();
            Expression expression = this.fontWeightValue;
            int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0);
            DivPoint divPoint = this.offset;
            int iMo122799c = iHashCode2 + (divPoint != null ? divPoint.mo122799c() : 0) + this.textColor.hashCode();
            this._hash = Integer.valueOf(iMo122799c);
            return iMo122799c;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonParserKt.m123402i(jSONObject, "font_size", this.fontSize);
            JsonParserKt.m123403j(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivSlider$TextStyle$writeToJSON$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivSizeUnit v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivSizeUnit.INSTANCE.m128120b(v2);
                }
            });
            JsonParserKt.m123403j(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivSlider$TextStyle$writeToJSON$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonParserKt.m123402i(jSONObject, "font_weight_value", this.fontWeightValue);
            DivPoint divPoint = this.offset;
            if (divPoint != null) {
                jSONObject.put("offset", divPoint.mo124139u());
            }
            JsonParserKt.m123403j(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f142008U = companion.m124188a(Double.valueOf(1.0d));
        f142009V = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f142010W = companion.m124188a(100L);
        f142011X = companion.m124188a(0L);
        f142012Y = companion.m124188a(DivVisibility.VISIBLE);
        f142013Z = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f142014a0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSlider$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f142015b0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSlider$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f142016c0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSlider$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f142017d0 = new ValueValidator() { // from class: com.yandex.div2.zc
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSlider.m128181F(((Double) obj).doubleValue());
            }
        };
        f142018e0 = new ValueValidator() { // from class: com.yandex.div2.ad
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSlider.m128182G(((Long) obj).longValue());
            }
        };
        f142019f0 = new ValueValidator() { // from class: com.yandex.div2.bd
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSlider.m128183H(((Long) obj).longValue());
            }
        };
        f142020g0 = new ListValidator() { // from class: com.yandex.div2.cd
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSlider.m128184I(list);
            }
        };
        f142021h0 = new Function2<ParsingEnvironment, JSONObject, DivSlider>() { // from class: com.yandex.div2.DivSlider$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSlider invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivSlider.INSTANCE.m128202a(env, it);
            }
        };
    }

    public DivSlider(DivAccessibility divAccessibility, Expression expression, Expression expression2, Expression alpha, List list, DivBorder divBorder, Expression expression3, List list2, List list3, DivFocus divFocus, DivSize height, String str, DivLayoutProvider divLayoutProvider, DivEdgeInsets divEdgeInsets, Expression maxValue, Expression minValue, DivEdgeInsets divEdgeInsets2, List list4, Expression expression4, Expression expression5, DivAccessibility divAccessibility2, List list5, DivDrawable divDrawable, TextStyle textStyle, String str2, DivDrawable thumbStyle, TextStyle textStyle2, String str3, DivDrawable divDrawable2, DivDrawable divDrawable3, List list6, DivDrawable trackActiveStyle, DivDrawable trackInactiveStyle, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list7, List list8, List list9, Expression visibility, DivVisibilityAction divVisibilityAction, List list10, DivSize width) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(maxValue, "maxValue");
        Intrinsics.m151744j(minValue, "minValue");
        Intrinsics.m151744j(thumbStyle, "thumbStyle");
        Intrinsics.m151744j(trackActiveStyle, "trackActiveStyle");
        Intrinsics.m151744j(trackInactiveStyle, "trackInactiveStyle");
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
        this.extensions = list3;
        this.focus = divFocus;
        this.height = height;
        this.id = str;
        this.layoutProvider = divLayoutProvider;
        this.margins = divEdgeInsets;
        this.maxValue = maxValue;
        this.minValue = minValue;
        this.paddings = divEdgeInsets2;
        this.ranges = list4;
        this.reuseId = expression4;
        this.rowSpan = expression5;
        this.secondaryValueAccessibility = divAccessibility2;
        this.selectedActions = list5;
        this.thumbSecondaryStyle = divDrawable;
        this.thumbSecondaryTextStyle = textStyle;
        this.thumbSecondaryValueVariable = str2;
        this.thumbStyle = thumbStyle;
        this.thumbTextStyle = textStyle2;
        this.thumbValueVariable = str3;
        this.tickMarkActiveStyle = divDrawable2;
        this.tickMarkInactiveStyle = divDrawable3;
        this.tooltips = list6;
        this.trackActiveStyle = trackActiveStyle;
        this.trackInactiveStyle = trackInactiveStyle;
        this.transform = divTransform;
        this.transitionChange = divChangeTransition;
        this.transitionIn = divAppearanceTransition;
        this.transitionOut = divAppearanceTransition2;
        this.transitionTriggers = list7;
        this.variableTriggers = list8;
        this.variables = list9;
        this.visibility = visibility;
        this.visibilityAction = divVisibilityAction;
        this.visibilityActions = list10;
        this.width = width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final boolean m128181F(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final boolean m128182G(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m128183H(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final boolean m128184I(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ DivSlider m128198X(DivSlider divSlider, DivAccessibility divAccessibility, Expression expression, Expression expression2, Expression expression3, List list, DivBorder divBorder, Expression expression4, List list2, List list3, DivFocus divFocus, DivSize divSize, String str, DivLayoutProvider divLayoutProvider, DivEdgeInsets divEdgeInsets, Expression expression5, Expression expression6, DivEdgeInsets divEdgeInsets2, List list4, Expression expression7, Expression expression8, DivAccessibility divAccessibility2, List list5, DivDrawable divDrawable, TextStyle textStyle, String str2, DivDrawable divDrawable2, TextStyle textStyle2, String str3, DivDrawable divDrawable3, DivDrawable divDrawable4, List list6, DivDrawable divDrawable5, DivDrawable divDrawable6, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list7, List list8, List list9, Expression expression9, DivVisibilityAction divVisibilityAction, List list10, DivSize divSize2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        DivAccessibility accessibility = (i3 & 1) != 0 ? divSlider.getAccessibility() : divAccessibility;
        Expression alignmentHorizontal = (i3 & 2) != 0 ? divSlider.getAlignmentHorizontal() : expression;
        Expression alignmentVertical = (i3 & 4) != 0 ? divSlider.getAlignmentVertical() : expression2;
        Expression alpha = (i3 & 8) != 0 ? divSlider.getAlpha() : expression3;
        List background = (i3 & 16) != 0 ? divSlider.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : list;
        DivBorder border = (i3 & 32) != 0 ? divSlider.getBorder() : divBorder;
        Expression columnSpan = (i3 & 64) != 0 ? divSlider.getColumnSpan() : expression4;
        List disappearActions = (i3 & 128) != 0 ? divSlider.getDisappearActions() : list2;
        List extensions = (i3 & 256) != 0 ? divSlider.getExtensions() : list3;
        DivFocus focus = (i3 & 512) != 0 ? divSlider.getFocus() : divFocus;
        DivSize height = (i3 & 1024) != 0 ? divSlider.getHeight() : divSize;
        String id = (i3 & C13781a.f101803n) != 0 ? divSlider.getId() : str;
        DivLayoutProvider layoutProvider = (i3 & 4096) != 0 ? divSlider.getLayoutProvider() : divLayoutProvider;
        DivEdgeInsets margins = (i3 & Segment.SIZE) != 0 ? divSlider.getMargins() : divEdgeInsets;
        Expression expression10 = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divSlider.maxValue : expression5;
        Expression expression11 = (i3 & 32768) != 0 ? divSlider.minValue : expression6;
        DivEdgeInsets paddings = (i3 & 65536) != 0 ? divSlider.getPaddings() : divEdgeInsets2;
        Expression expression12 = expression11;
        List list11 = (i3 & 131072) != 0 ? divSlider.ranges : list4;
        return divSlider.m128199W(accessibility, alignmentHorizontal, alignmentVertical, alpha, background, border, columnSpan, disappearActions, extensions, focus, height, id, layoutProvider, margins, expression10, expression12, paddings, list11, (i3 & 262144) != 0 ? divSlider.getReuseId() : expression7, (i3 & 524288) != 0 ? divSlider.getRowSpan() : expression8, (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divSlider.secondaryValueAccessibility : divAccessibility2, (i3 & 2097152) != 0 ? divSlider.getSelectedActions() : list5, (i3 & 4194304) != 0 ? divSlider.thumbSecondaryStyle : divDrawable, (i3 & 8388608) != 0 ? divSlider.thumbSecondaryTextStyle : textStyle, (i3 & 16777216) != 0 ? divSlider.thumbSecondaryValueVariable : str2, (i3 & 33554432) != 0 ? divSlider.thumbStyle : divDrawable2, (i3 & 67108864) != 0 ? divSlider.thumbTextStyle : textStyle2, (i3 & 134217728) != 0 ? divSlider.thumbValueVariable : str3, (i3 & DriveFile.MODE_READ_ONLY) != 0 ? divSlider.tickMarkActiveStyle : divDrawable3, (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? divSlider.tickMarkInactiveStyle : divDrawable4, (i3 & 1073741824) != 0 ? divSlider.getTooltips() : list6, (i3 & Integer.MIN_VALUE) != 0 ? divSlider.trackActiveStyle : divDrawable5, (i4 & 1) != 0 ? divSlider.trackInactiveStyle : divDrawable6, (i4 & 2) != 0 ? divSlider.getTransform() : divTransform, (i4 & 4) != 0 ? divSlider.getTransitionChange() : divChangeTransition, (i4 & 8) != 0 ? divSlider.getTransitionIn() : divAppearanceTransition, (i4 & 16) != 0 ? divSlider.getTransitionOut() : divAppearanceTransition2, (i4 & 32) != 0 ? divSlider.getTransitionTriggers() : list7, (i4 & 64) != 0 ? divSlider.getVariableTriggers() : list8, (i4 & 128) != 0 ? divSlider.getVariables() : list9, (i4 & 256) != 0 ? divSlider.getVisibility() : expression9, (i4 & 512) != 0 ? divSlider.getVisibilityAction() : divVisibilityAction, (i4 & 1024) != 0 ? divSlider.getVisibilityActions() : list10, (i4 & C13781a.f101803n) != 0 ? divSlider.getWidth() : divSize2);
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: A, reason: from getter */
    public DivBorder getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: W */
    public DivSlider m128199W(DivAccessibility accessibility, Expression alignmentHorizontal, Expression alignmentVertical, Expression alpha, List background, DivBorder border, Expression columnSpan, List disappearActions, List extensions, DivFocus focus, DivSize height, String id, DivLayoutProvider layoutProvider, DivEdgeInsets margins, Expression maxValue, Expression minValue, DivEdgeInsets paddings, List ranges, Expression reuseId, Expression rowSpan, DivAccessibility secondaryValueAccessibility, List selectedActions, DivDrawable thumbSecondaryStyle, TextStyle thumbSecondaryTextStyle, String thumbSecondaryValueVariable, DivDrawable thumbStyle, TextStyle thumbTextStyle, String thumbValueVariable, DivDrawable tickMarkActiveStyle, DivDrawable tickMarkInactiveStyle, List tooltips, DivDrawable trackActiveStyle, DivDrawable trackInactiveStyle, DivTransform transform, DivChangeTransition transitionChange, DivAppearanceTransition transitionIn, DivAppearanceTransition transitionOut, List transitionTriggers, List variableTriggers, List variables, Expression visibility, DivVisibilityAction visibilityAction, List visibilityActions, DivSize width) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(maxValue, "maxValue");
        Intrinsics.m151744j(minValue, "minValue");
        Intrinsics.m151744j(thumbStyle, "thumbStyle");
        Intrinsics.m151744j(trackActiveStyle, "trackActiveStyle");
        Intrinsics.m151744j(trackInactiveStyle, "trackInactiveStyle");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        return new DivSlider(accessibility, alignmentHorizontal, alignmentVertical, alpha, background, border, columnSpan, disappearActions, extensions, focus, height, id, layoutProvider, margins, maxValue, minValue, paddings, ranges, reuseId, rowSpan, secondaryValueAccessibility, selectedActions, thumbSecondaryStyle, thumbSecondaryTextStyle, thumbSecondaryValueVariable, thumbStyle, thumbTextStyle, thumbValueVariable, tickMarkActiveStyle, tickMarkInactiveStyle, tooltips, trackActiveStyle, trackInactiveStyle, transform, transitionChange, transitionIn, transitionOut, transitionTriggers, variableTriggers, variables, visibility, visibilityAction, visibilityActions, width);
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public List getVariableTriggers() {
        return this.variableTriggers;
    }

    /* JADX INFO: renamed from: Z */
    public /* synthetic */ int m128201Z() {
        return AbstractC28160c.m168074a(this);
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
        int iMo122799c8;
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode();
        DivAccessibility accessibility = getAccessibility();
        int iMo122799c9 = 0;
        int iMo122799c10 = iHashCode + (accessibility != null ? accessibility.mo122799c() : 0);
        Expression alignmentHorizontal = getAlignmentHorizontal();
        int iHashCode2 = iMo122799c10 + (alignmentHorizontal != null ? alignmentHorizontal.hashCode() : 0);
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
        int iHashCode5 = iMo122799c12 + (id != null ? id.hashCode() : 0);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        int iMo122799c13 = iHashCode5 + (layoutProvider != null ? layoutProvider.mo122799c() : 0);
        DivEdgeInsets margins = getMargins();
        int iMo122799c14 = iMo122799c13 + (margins != null ? margins.mo122799c() : 0) + this.maxValue.hashCode() + this.minValue.hashCode();
        DivEdgeInsets paddings = getPaddings();
        int iMo122799c15 = iMo122799c14 + (paddings != null ? paddings.mo122799c() : 0);
        List list = this.ranges;
        if (list != null) {
            Iterator it4 = list.iterator();
            iMo122799c4 = 0;
            while (it4.hasNext()) {
                iMo122799c4 += ((Range) it4.next()).mo122799c();
            }
        } else {
            iMo122799c4 = 0;
        }
        int i6 = iMo122799c15 + iMo122799c4;
        Expression reuseId = getReuseId();
        int iHashCode6 = i6 + (reuseId != null ? reuseId.hashCode() : 0);
        Expression rowSpan = getRowSpan();
        int iHashCode7 = iHashCode6 + (rowSpan != null ? rowSpan.hashCode() : 0);
        DivAccessibility divAccessibility = this.secondaryValueAccessibility;
        int iMo122799c16 = iHashCode7 + (divAccessibility != null ? divAccessibility.mo122799c() : 0);
        List selectedActions = getSelectedActions();
        if (selectedActions != null) {
            Iterator it5 = selectedActions.iterator();
            iMo122799c5 = 0;
            while (it5.hasNext()) {
                iMo122799c5 += ((DivAction) it5.next()).mo122799c();
            }
        } else {
            iMo122799c5 = 0;
        }
        int i7 = iMo122799c16 + iMo122799c5;
        DivDrawable divDrawable = this.thumbSecondaryStyle;
        int iMo122799c17 = i7 + (divDrawable != null ? divDrawable.mo122799c() : 0);
        TextStyle textStyle = this.thumbSecondaryTextStyle;
        int iMo122799c18 = iMo122799c17 + (textStyle != null ? textStyle.mo122799c() : 0);
        String str = this.thumbSecondaryValueVariable;
        int iHashCode8 = iMo122799c18 + (str != null ? str.hashCode() : 0) + this.thumbStyle.mo122799c();
        TextStyle textStyle2 = this.thumbTextStyle;
        int iMo122799c19 = iHashCode8 + (textStyle2 != null ? textStyle2.mo122799c() : 0);
        String str2 = this.thumbValueVariable;
        int iHashCode9 = iMo122799c19 + (str2 != null ? str2.hashCode() : 0);
        DivDrawable divDrawable2 = this.tickMarkActiveStyle;
        int iMo122799c20 = iHashCode9 + (divDrawable2 != null ? divDrawable2.mo122799c() : 0);
        DivDrawable divDrawable3 = this.tickMarkInactiveStyle;
        int iMo122799c21 = iMo122799c20 + (divDrawable3 != null ? divDrawable3.mo122799c() : 0);
        List tooltips = getTooltips();
        if (tooltips != null) {
            Iterator it6 = tooltips.iterator();
            iMo122799c6 = 0;
            while (it6.hasNext()) {
                iMo122799c6 += ((DivTooltip) it6.next()).mo122799c();
            }
        } else {
            iMo122799c6 = 0;
        }
        int iMo122799c22 = iMo122799c21 + iMo122799c6 + this.trackActiveStyle.mo122799c() + this.trackInactiveStyle.mo122799c();
        DivTransform transform = getTransform();
        int iMo122799c23 = iMo122799c22 + (transform != null ? transform.mo122799c() : 0);
        DivChangeTransition transitionChange = getTransitionChange();
        int iMo122799c24 = iMo122799c23 + (transitionChange != null ? transitionChange.mo122799c() : 0);
        DivAppearanceTransition transitionIn = getTransitionIn();
        int iMo122799c25 = iMo122799c24 + (transitionIn != null ? transitionIn.mo122799c() : 0);
        DivAppearanceTransition transitionOut = getTransitionOut();
        int iMo122799c26 = iMo122799c25 + (transitionOut != null ? transitionOut.mo122799c() : 0);
        List transitionTriggers = getTransitionTriggers();
        int iHashCode10 = iMo122799c26 + (transitionTriggers != null ? transitionTriggers.hashCode() : 0);
        List variableTriggers = getVariableTriggers();
        if (variableTriggers != null) {
            Iterator it7 = variableTriggers.iterator();
            iMo122799c7 = 0;
            while (it7.hasNext()) {
                iMo122799c7 += ((DivTrigger) it7.next()).mo122799c();
            }
        } else {
            iMo122799c7 = 0;
        }
        int i8 = iHashCode10 + iMo122799c7;
        List variables = getVariables();
        if (variables != null) {
            Iterator it8 = variables.iterator();
            iMo122799c8 = 0;
            while (it8.hasNext()) {
                iMo122799c8 += ((DivVariable) it8.next()).mo122799c();
            }
        } else {
            iMo122799c8 = 0;
        }
        int iHashCode11 = i8 + iMo122799c8 + getVisibility().hashCode();
        DivVisibilityAction visibilityAction = getVisibilityAction();
        int iMo122799c27 = iHashCode11 + (visibilityAction != null ? visibilityAction.mo122799c() : 0);
        List visibilityActions = getVisibilityActions();
        if (visibilityActions != null) {
            Iterator it9 = visibilityActions.iterator();
            while (it9.hasNext()) {
                iMo122799c9 += ((DivVisibilityAction) it9.next()).mo122799c();
            }
        }
        int iMo122799c28 = iMo122799c27 + iMo122799c9 + getWidth().mo122799c();
        this._hash = Integer.valueOf(iMo122799c28);
        return iMo122799c28;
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

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: l, reason: from getter */
    public List getTooltips() {
        return this.tooltips;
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
        JsonParserKt.m123403j(jSONObject, "alignment_horizontal", getAlignmentHorizontal(), new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivSlider$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "alignment_vertical", getAlignmentVertical(), new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivSlider$writeToJSON$2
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
        DivLayoutProvider layoutProvider = getLayoutProvider();
        if (layoutProvider != null) {
            jSONObject.put("layout_provider", layoutProvider.mo124139u());
        }
        DivEdgeInsets margins = getMargins();
        if (margins != null) {
            jSONObject.put("margins", margins.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "max_value", this.maxValue);
        JsonParserKt.m123402i(jSONObject, "min_value", this.minValue);
        DivEdgeInsets paddings = getPaddings();
        if (paddings != null) {
            jSONObject.put("paddings", paddings.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "ranges", this.ranges);
        JsonParserKt.m123402i(jSONObject, "reuse_id", getReuseId());
        JsonParserKt.m123402i(jSONObject, "row_span", getRowSpan());
        DivAccessibility divAccessibility = this.secondaryValueAccessibility;
        if (divAccessibility != null) {
            jSONObject.put("secondary_value_accessibility", divAccessibility.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "selected_actions", getSelectedActions());
        DivDrawable divDrawable = this.thumbSecondaryStyle;
        if (divDrawable != null) {
            jSONObject.put("thumb_secondary_style", divDrawable.mo124139u());
        }
        TextStyle textStyle = this.thumbSecondaryTextStyle;
        if (textStyle != null) {
            jSONObject.put("thumb_secondary_text_style", textStyle.mo124139u());
        }
        JsonParserKt.m123401h(jSONObject, "thumb_secondary_value_variable", this.thumbSecondaryValueVariable, null, 4, null);
        DivDrawable divDrawable2 = this.thumbStyle;
        if (divDrawable2 != null) {
            jSONObject.put("thumb_style", divDrawable2.mo124139u());
        }
        TextStyle textStyle2 = this.thumbTextStyle;
        if (textStyle2 != null) {
            jSONObject.put("thumb_text_style", textStyle2.mo124139u());
        }
        JsonParserKt.m123401h(jSONObject, "thumb_value_variable", this.thumbValueVariable, null, 4, null);
        DivDrawable divDrawable3 = this.tickMarkActiveStyle;
        if (divDrawable3 != null) {
            jSONObject.put("tick_mark_active_style", divDrawable3.mo124139u());
        }
        DivDrawable divDrawable4 = this.tickMarkInactiveStyle;
        if (divDrawable4 != null) {
            jSONObject.put("tick_mark_inactive_style", divDrawable4.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "tooltips", getTooltips());
        DivDrawable divDrawable5 = this.trackActiveStyle;
        if (divDrawable5 != null) {
            jSONObject.put("track_active_style", divDrawable5.mo124139u());
        }
        DivDrawable divDrawable6 = this.trackInactiveStyle;
        if (divDrawable6 != null) {
            jSONObject.put("track_inactive_style", divDrawable6.mo124139u());
        }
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
        JsonParserKt.m123400g(jSONObject, "transition_triggers", getTransitionTriggers(), new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivSlider$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "slider", null, 4, null);
        JsonParserKt.m123399f(jSONObject, "variable_triggers", getVariableTriggers());
        JsonParserKt.m123399f(jSONObject, "variables", getVariables());
        JsonParserKt.m123403j(jSONObject, "visibility", getVisibility(), new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivSlider$writeToJSON$4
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
