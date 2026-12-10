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
@Metadata(m150670d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bR\b\u0016\u0018\u0000 \u009f\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004 \u0001¡\u0001B\u0087\u0005\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006\u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0006\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010,\u0012\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0006\u0012\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006\u0012\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\r\u0012\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020$0\u0006\u0012\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\r\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010<\u0012\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010\r\u0012\u0006\u0010A\u001a\u00020\u001a\u0012\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\r\u0012\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\r\u0012\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u0006\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H\u0012\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\r\u0012\b\b\u0002\u0010K\u001a\u00020\"¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020$H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bQ\u0010RJ\u0091\u0005\u0010S\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00062\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00062\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00062\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00062\b\b\u0002\u0010#\u001a\u00020\"2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00062\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00062\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r2\n\b\u0002\u00100\u001a\u0004\u0018\u00010,2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00062\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00062\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\r2\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020$0\u00062\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\r2\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010<2\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010\r2\b\b\u0002\u0010A\u001a\u00020\u001a2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\r2\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\r2\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00062\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H2\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\r2\b\b\u0002\u0010K\u001a\u00020\"H\u0016¢\u0006\u0004\bS\u0010TR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010Z\u001a\u0004\b]\u0010\\R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010Z\u001a\u0004\bU\u0010\\R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\bY\u0010aR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010Z\u001a\u0004\bb\u0010\\R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010`\u001a\u0004\bh\u0010aR\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010`\u001a\u0004\bj\u0010aR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010ZR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010ZR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010ZR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010ZR\u001c\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010ZR\u001a\u0010#\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010ZR\u001c\u0010&\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010ZR\u001c\u0010'\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010v\u001a\u0004\bw\u0010xR\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010y\u001a\u0004\bz\u0010{R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010ZR\u001c\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b|\u0010ZR\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b}\u0010~\u001a\u0004\bg\u0010\u007fR\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bz\u0010`R\u001d\u00100\u001a\u0004\u0018\u00010,8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0080\u0001\u0010~\u001a\u0004\b|\u0010\u007fR#\u00101\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0081\u0001\u0010Z\u001a\u0004\bk\u0010\\R\"\u00102\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\bi\u0010\\R#\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0082\u0001\u0010`\u001a\u0004\b}\u0010aR\u001b\u00105\u001a\b\u0012\u0004\u0012\u00020$0\u00068\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010ZR#\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0084\u0001\u0010`\u001a\u0004\bo\u0010aR\u001f\u00109\u001a\u0004\u0018\u0001088\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\b^\u0010\u0087\u0001R\u001f\u0010;\u001a\u0004\u0018\u00010:8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0005\bq\u0010\u008a\u0001R \u0010=\u001a\u0004\u0018\u00010<8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u0081\u0001\u0010\u008d\u0001R\u001f\u0010>\u001a\u0004\u0018\u00010<8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008e\u0001\u0010\u008c\u0001\u001a\u0005\bp\u0010\u008d\u0001R#\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008f\u0001\u0010`\u001a\u0004\br\u0010aR\u0015\u0010A\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010vR$\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010`\u001a\u0005\b\u0092\u0001\u0010aR#\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0093\u0001\u0010`\u001a\u0004\bf\u0010aR\"\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u00068\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010Z\u001a\u0005\b\u0095\u0001\u0010\\R \u0010I\u001a\u0004\u0018\u00010H8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0080\u0001\u0010\u0098\u0001R#\u0010J\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0099\u0001\u0010`\u001a\u0004\b_\u0010aR\u001c\u0010K\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010s\u001a\u0005\b\u009b\u0001\u0010uR\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010$8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006¢\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivSelect;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "alignmentVertical", "", "alpha", "", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivBorder;", "border", "", "columnSpan", "Lcom/yandex/div2/DivDisappearAction;", "disappearActions", "Lcom/yandex/div2/DivExtension;", "extensions", "Lcom/yandex/div2/DivFocus;", "focus", "", TtmlNode.ATTR_TTS_FONT_FAMILY, TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "fontWeightValue", "Lcom/yandex/div2/DivSize;", "height", "", "hintColor", "hintText", "id", "Lcom/yandex/div2/DivLayoutProvider;", "layoutProvider", "letterSpacing", "lineHeight", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "Lcom/yandex/div2/DivSelect$Option;", "options", "paddings", "reuseId", "rowSpan", "Lcom/yandex/div2/DivAction;", "selectedActions", "textColor", "Lcom/yandex/div2/DivTooltip;", "tooltips", "Lcom/yandex/div2/DivTransform;", "transform", "Lcom/yandex/div2/DivChangeTransition;", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransition;", "transitionIn", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", "valueVariable", "Lcom/yandex/div2/DivTrigger;", "variableTriggers", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div2/DivVisibility;", "visibility", "Lcom/yandex/div2/DivVisibilityAction;", "visibilityAction", "visibilityActions", "width", "<init>", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivSize;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/lang/String;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "o0", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivSize;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/lang/String;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivSelect;", "a", "Lcom/yandex/div2/DivAccessibility;", "t", "()Lcom/yandex/div2/DivAccessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/json/expressions/Expression;", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "Lcom/yandex/div2/DivBorder;", "A", "()Lcom/yandex/div2/DivBorder;", "g", "h", "o", "i", CampaignEx.JSON_KEY_AD_Q, "j", "Lcom/yandex/div2/DivFocus;", "s", "()Lcom/yandex/div2/DivFocus;", "l", "m", C13832nb.f102296q, TtmlNode.TAG_P, "Lcom/yandex/div2/DivSize;", "getHeight", "()Lcom/yandex/div2/DivSize;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/yandex/div2/DivLayoutProvider;", "x", "()Lcom/yandex/div2/DivLayoutProvider;", "v", "w", "Lcom/yandex/div2/DivEdgeInsets;", "()Lcom/yandex/div2/DivEdgeInsets;", "y", "z", "B", "C", "D", "E", "Lcom/yandex/div2/DivTransform;", "()Lcom/yandex/div2/DivTransform;", "F", "Lcom/yandex/div2/DivChangeTransition;", "()Lcom/yandex/div2/DivChangeTransition;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/yandex/div2/DivAppearanceTransition;", "()Lcom/yandex/div2/DivAppearanceTransition;", "H", "I", "J", "K", "q0", "L", "M", "getVisibility", "N", "Lcom/yandex/div2/DivVisibilityAction;", "()Lcom/yandex/div2/DivVisibilityAction;", "O", "P", "getWidth", "Q", "Ljava/lang/Integer;", "_hash", "R", "Companion", "Option", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivSelect implements JSONSerializable, Hashable, DivBase {

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: S */
    private static final Expression f141361S;

    /* JADX INFO: renamed from: T */
    private static final Expression f141362T;

    /* JADX INFO: renamed from: U */
    private static final Expression f141363U;

    /* JADX INFO: renamed from: V */
    private static final Expression f141364V;

    /* JADX INFO: renamed from: W */
    private static final DivSize.WrapContent f141365W;

    /* JADX INFO: renamed from: X */
    private static final Expression f141366X;

    /* JADX INFO: renamed from: Y */
    private static final Expression f141367Y;

    /* JADX INFO: renamed from: Z */
    private static final Expression f141368Z;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f141369a0;

    /* JADX INFO: renamed from: b0 */
    private static final DivSize.MatchParent f141370b0;

    /* JADX INFO: renamed from: c0 */
    private static final TypeHelper f141371c0;

    /* JADX INFO: renamed from: d0 */
    private static final TypeHelper f141372d0;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f141373e0;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f141374f0;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f141375g0;

    /* JADX INFO: renamed from: h0 */
    private static final ValueValidator f141376h0;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f141377i0;

    /* JADX INFO: renamed from: j0 */
    private static final ValueValidator f141378j0;

    /* JADX INFO: renamed from: k0 */
    private static final ValueValidator f141379k0;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f141380l0;

    /* JADX INFO: renamed from: m0 */
    private static final ListValidator f141381m0;

    /* JADX INFO: renamed from: n0 */
    private static final ValueValidator f141382n0;

    /* JADX INFO: renamed from: o0 */
    private static final ListValidator f141383o0;

    /* JADX INFO: renamed from: p0 */
    private static final Function2 f141384p0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Expression rowSpan;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final List selectedActions;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Expression textColor;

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
    public final String valueVariable;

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
    public final Expression fontFamily;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Expression fontSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Expression fontSizeUnit;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Expression fontWeight;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Expression fontWeightValue;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DivSize height;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Expression hintColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Expression hintText;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final DivLayoutProvider layoutProvider;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Expression letterSpacing;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Expression lineHeight;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final DivEdgeInsets margins;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final List options;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final DivEdgeInsets paddings;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Expression reuseId;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u000eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u000eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0011R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u000eR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u0014\u0010+\u001a\u00020*8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002010-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00150-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00100R\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002050-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002050\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u000eR\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006;"}, m150671d2 = {"Lcom/yandex/div2/DivSelect$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivSelect;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSelect;", "Lcom/yandex/div/json/expressions/Expression;", "", "ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "COLUMN_SPAN_VALIDATOR", "FONT_SIZE_DEFAULT_VALUE", "Lcom/yandex/div2/DivSizeUnit;", "FONT_SIZE_UNIT_DEFAULT_VALUE", "FONT_SIZE_VALIDATOR", "Lcom/yandex/div2/DivFontWeight;", "FONT_WEIGHT_DEFAULT_VALUE", "FONT_WEIGHT_VALUE_VALIDATOR", "Lcom/yandex/div2/DivSize$WrapContent;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "", "HINT_COLOR_DEFAULT_VALUE", "LETTER_SPACING_DEFAULT_VALUE", "LINE_HEIGHT_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div2/DivSelect$Option;", "OPTIONS_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "ROW_SPAN_VALIDATOR", "TEXT_COLOR_DEFAULT_VALUE", "Lcom/yandex/div2/DivTransitionTrigger;", "TRANSITION_TRIGGERS_VALIDATOR", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "TYPE_HELPER_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentVertical;", "TYPE_HELPER_ALIGNMENT_VERTICAL", "TYPE_HELPER_FONT_SIZE_UNIT", "TYPE_HELPER_FONT_WEIGHT", "Lcom/yandex/div2/DivVisibility;", "TYPE_HELPER_VISIBILITY", "VISIBILITY_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "WIDTH_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivSelect m127772a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivAccessibility divAccessibility = (DivAccessibility) JsonParser.m123345C(json, "accessibility", DivAccessibility.INSTANCE.m124609b(), logger, env);
            Expression expressionM123355M = JsonParser.m123355M(json, "alignment_horizontal", DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, DivSelect.f141371c0);
            Expression expressionM123355M2 = JsonParser.m123355M(json, "alignment_vertical", DivAlignmentVertical.INSTANCE.m124794a(), logger, env, DivSelect.f141372d0);
            Function1 function1M123465c = ParsingConvertersKt.m123465c();
            ValueValidator valueValidator = DivSelect.f141376h0;
            Expression expression = DivSelect.f141361S;
            TypeHelper typeHelper = TypeHelpersKt.f135654d;
            Expression expressionM123354L = JsonParser.m123354L(json, "alpha", function1M123465c, valueValidator, logger, env, expression, typeHelper);
            if (expressionM123354L == null) {
                expressionM123354L = DivSelect.f141361S;
            }
            Expression expression2 = expressionM123354L;
            List listM123362T = JsonParser.m123362T(json, C23480G2.f163257g, DivBackground.INSTANCE.m124916b(), logger, env);
            DivBorder divBorder = (DivBorder) JsonParser.m123345C(json, "border", DivBorder.INSTANCE.m124987b(), logger, env);
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator2 = DivSelect.f141377i0;
            TypeHelper typeHelper2 = TypeHelpersKt.f135652b;
            Expression expressionM123353K = JsonParser.m123353K(json, "column_span", function1M123466d, valueValidator2, logger, env, typeHelper2);
            List listM123362T2 = JsonParser.m123362T(json, "disappear_actions", DivDisappearAction.INSTANCE.m125563b(), logger, env);
            List listM123362T3 = JsonParser.m123362T(json, "extensions", DivExtension.INSTANCE.m125703b(), logger, env);
            DivFocus divFocus = (DivFocus) JsonParser.m123345C(json, "focus", DivFocus.INSTANCE.m125877b(), logger, env);
            TypeHelper typeHelper3 = TypeHelpersKt.f135653c;
            Expression expressionM123352J = JsonParser.m123352J(json, "font_family", logger, env, typeHelper3);
            Expression expressionM123354L2 = JsonParser.m123354L(json, "font_size", ParsingConvertersKt.m123466d(), DivSelect.f141378j0, logger, env, DivSelect.f141362T, typeHelper2);
            if (expressionM123354L2 == null) {
                expressionM123354L2 = DivSelect.f141362T;
            }
            Expression expression3 = expressionM123354L2;
            Expression expressionM123356N = JsonParser.m123356N(json, "font_size_unit", DivSizeUnit.INSTANCE.m128119a(), logger, env, DivSelect.f141363U, DivSelect.f141373e0);
            if (expressionM123356N == null) {
                expressionM123356N = DivSelect.f141363U;
            }
            Expression expression4 = expressionM123356N;
            Expression expressionM123356N2 = JsonParser.m123356N(json, "font_weight", DivFontWeight.INSTANCE.m125904a(), logger, env, DivSelect.f141364V, DivSelect.f141374f0);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivSelect.f141364V;
            }
            Expression expression5 = expressionM123356N2;
            Expression expressionM123353K2 = JsonParser.m123353K(json, "font_weight_value", ParsingConvertersKt.m123466d(), DivSelect.f141379k0, logger, env, typeHelper2);
            DivSize.Companion companion = DivSize.INSTANCE;
            DivSize divSize = (DivSize) JsonParser.m123345C(json, "height", companion.m128100b(), logger, env);
            if (divSize == null) {
                divSize = DivSelect.f141365W;
            }
            DivSize divSize2 = divSize;
            Intrinsics.m151743i(divSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
            Function1 function1M123467e = ParsingConvertersKt.m123467e();
            Expression expression6 = DivSelect.f141366X;
            TypeHelper typeHelper4 = TypeHelpersKt.f135656f;
            Expression expressionM123356N3 = JsonParser.m123356N(json, "hint_color", function1M123467e, logger, env, expression6, typeHelper4);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivSelect.f141366X;
            }
            Expression expression7 = expressionM123356N3;
            Expression expressionM123352J2 = JsonParser.m123352J(json, "hint_text", logger, env, typeHelper3);
            String str = (String) JsonParser.m123347E(json, "id", logger, env);
            DivLayoutProvider divLayoutProvider = (DivLayoutProvider) JsonParser.m123345C(json, "layout_provider", DivLayoutProvider.INSTANCE.m127068b(), logger, env);
            Expression expressionM123356N4 = JsonParser.m123356N(json, "letter_spacing", ParsingConvertersKt.m123465c(), logger, env, DivSelect.f141367Y, typeHelper);
            if (expressionM123356N4 == null) {
                expressionM123356N4 = DivSelect.f141367Y;
            }
            Expression expression8 = expressionM123356N4;
            Expression expressionM123353K3 = JsonParser.m123353K(json, "line_height", ParsingConvertersKt.m123466d(), DivSelect.f141380l0, logger, env, typeHelper2);
            DivEdgeInsets.Companion companion2 = DivEdgeInsets.INSTANCE;
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", companion2.m125648b(), logger, env);
            List listM123344B = JsonParser.m123344B(json, "options", Option.INSTANCE.m127781b(), DivSelect.f141381m0, logger, env);
            Intrinsics.m151743i(listM123344B, "readList(json, \"options\"…S_VALIDATOR, logger, env)");
            DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", companion2.m125648b(), logger, env);
            Expression expressionM123352J3 = JsonParser.m123352J(json, "reuse_id", logger, env, typeHelper3);
            Expression expressionM123353K4 = JsonParser.m123353K(json, "row_span", ParsingConvertersKt.m123466d(), DivSelect.f141382n0, logger, env, typeHelper2);
            List listM123362T4 = JsonParser.m123362T(json, "selected_actions", DivAction.INSTANCE.m124647b(), logger, env);
            Expression expressionM123356N5 = JsonParser.m123356N(json, "text_color", ParsingConvertersKt.m123467e(), logger, env, DivSelect.f141368Z, typeHelper4);
            if (expressionM123356N5 == null) {
                expressionM123356N5 = DivSelect.f141368Z;
            }
            Expression expression9 = expressionM123356N5;
            List listM123362T5 = JsonParser.m123362T(json, "tooltips", DivTooltip.INSTANCE.m129346b(), logger, env);
            DivTransform divTransform = (DivTransform) JsonParser.m123345C(json, "transform", DivTransform.INSTANCE.m129380b(), logger, env);
            DivChangeTransition divChangeTransition = (DivChangeTransition) JsonParser.m123345C(json, "transition_change", DivChangeTransition.INSTANCE.m125061b(), logger, env);
            DivAppearanceTransition.Companion companion3 = DivAppearanceTransition.INSTANCE;
            DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_in", companion3.m124879b(), logger, env);
            DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_out", companion3.m124879b(), logger, env);
            List listM123359Q = JsonParser.m123359Q(json, "transition_triggers", DivTransitionTrigger.INSTANCE.m129400a(), DivSelect.f141383o0, logger, env);
            Object objM123377o = JsonParser.m123377o(json, "value_variable", logger, env);
            Intrinsics.m151743i(objM123377o, "read(json, \"value_variable\", logger, env)");
            String str2 = (String) objM123377o;
            List listM123362T6 = JsonParser.m123362T(json, "variable_triggers", DivTrigger.INSTANCE.m129410b(), logger, env);
            List listM123362T7 = JsonParser.m123362T(json, "variables", DivVariable.INSTANCE.m129469b(), logger, env);
            Expression expressionM123356N6 = JsonParser.m123356N(json, "visibility", DivVisibility.INSTANCE.m129679a(), logger, env, DivSelect.f141369a0, DivSelect.f141375g0);
            if (expressionM123356N6 == null) {
                expressionM123356N6 = DivSelect.f141369a0;
            }
            DivVisibilityAction.Companion companion4 = DivVisibilityAction.INSTANCE;
            DivVisibilityAction divVisibilityAction = (DivVisibilityAction) JsonParser.m123345C(json, "visibility_action", companion4.m129697b(), logger, env);
            List listM123362T8 = JsonParser.m123362T(json, "visibility_actions", companion4.m129697b(), logger, env);
            DivSize divSize3 = (DivSize) JsonParser.m123345C(json, "width", companion.m128100b(), logger, env);
            if (divSize3 == null) {
                divSize3 = DivSelect.f141370b0;
            }
            Intrinsics.m151743i(divSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
            return new DivSelect(divAccessibility, expressionM123355M, expressionM123355M2, expression2, listM123362T, divBorder, expressionM123353K, listM123362T2, listM123362T3, divFocus, expressionM123352J, expression3, expression4, expression5, expressionM123353K2, divSize2, expression7, expressionM123352J2, str, divLayoutProvider, expression8, expressionM123353K3, divEdgeInsets, listM123344B, divEdgeInsets2, expressionM123352J3, expressionM123353K4, listM123362T4, expression9, listM123362T5, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123359Q, str2, listM123362T6, listM123362T7, expressionM123356N6, divVisibilityAction, listM123362T8, divSize3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B)\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div2/DivSelect$Option;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", "text", "value", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "_hash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Option implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e */
        private static final Function2 f141435e = new Function2<ParsingEnvironment, JSONObject, Option>() { // from class: com.yandex.div2.DivSelect$Option$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSelect.Option invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivSelect.Option.INSTANCE.m127780a(env, it);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Expression text;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Expression value;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivSelect$Option$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivSelect$Option;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSelect$Option;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Option m127780a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                TypeHelper typeHelper = TypeHelpersKt.f135653c;
                Expression expressionM123352J = JsonParser.m123352J(json, "text", logger, env, typeHelper);
                Expression expressionM123383u = JsonParser.m123383u(json, "value", logger, env, typeHelper);
                Intrinsics.m151743i(expressionM123383u, "readExpression(json, \"va… env, TYPE_HELPER_STRING)");
                return new Option(expressionM123352J, expressionM123383u);
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m127781b() {
                return Option.f141435e;
            }
        }

        public Option(Expression expression, Expression value) {
            Intrinsics.m151744j(value, "value");
            this.text = expression;
            this.value = value;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode();
            Expression expression = this.text;
            int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0) + this.value.hashCode();
            this._hash = Integer.valueOf(iHashCode2);
            return iHashCode2;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonParserKt.m123402i(jSONObject, "text", this.text);
            JsonParserKt.m123402i(jSONObject, "value", this.value);
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f141361S = companion.m124188a(Double.valueOf(1.0d));
        f141362T = companion.m124188a(12L);
        f141363U = companion.m124188a(DivSizeUnit.SP);
        f141364V = companion.m124188a(DivFontWeight.REGULAR);
        f141365W = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f141366X = companion.m124188a(1929379840);
        f141367Y = companion.m124188a(Double.valueOf(0.0d));
        f141368Z = companion.m124188a(-16777216);
        f141369a0 = companion.m124188a(DivVisibility.VISIBLE);
        f141370b0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f141371c0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelect$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f141372d0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelect$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f141373e0 = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelect$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivSizeUnit);
            }
        });
        f141374f0 = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelect$Companion$TYPE_HELPER_FONT_WEIGHT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivFontWeight);
            }
        });
        f141375g0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelect$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f141376h0 = new ValueValidator() { // from class: com.yandex.div2.db
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelect.m127737J(((Double) obj).doubleValue());
            }
        };
        f141377i0 = new ValueValidator() { // from class: com.yandex.div2.eb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelect.m127738K(((Long) obj).longValue());
            }
        };
        f141378j0 = new ValueValidator() { // from class: com.yandex.div2.fb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelect.m127739L(((Long) obj).longValue());
            }
        };
        f141379k0 = new ValueValidator() { // from class: com.yandex.div2.gb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelect.m127740M(((Long) obj).longValue());
            }
        };
        f141380l0 = new ValueValidator() { // from class: com.yandex.div2.hb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelect.m127741N(((Long) obj).longValue());
            }
        };
        f141381m0 = new ListValidator() { // from class: com.yandex.div2.ib
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSelect.m127742O(list);
            }
        };
        f141382n0 = new ValueValidator() { // from class: com.yandex.div2.jb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelect.m127743P(((Long) obj).longValue());
            }
        };
        f141383o0 = new ListValidator() { // from class: com.yandex.div2.kb
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSelect.m127744Q(list);
            }
        };
        f141384p0 = new Function2<ParsingEnvironment, JSONObject, DivSelect>() { // from class: com.yandex.div2.DivSelect$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSelect invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivSelect.INSTANCE.m127772a(env, it);
            }
        };
    }

    public DivSelect(DivAccessibility divAccessibility, Expression expression, Expression expression2, Expression alpha, List list, DivBorder divBorder, Expression expression3, List list2, List list3, DivFocus divFocus, Expression expression4, Expression fontSize, Expression fontSizeUnit, Expression fontWeight, Expression expression5, DivSize height, Expression hintColor, Expression expression6, String str, DivLayoutProvider divLayoutProvider, Expression letterSpacing, Expression expression7, DivEdgeInsets divEdgeInsets, List options, DivEdgeInsets divEdgeInsets2, Expression expression8, Expression expression9, List list4, Expression textColor, List list5, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list6, String valueVariable, List list7, List list8, Expression visibility, DivVisibilityAction divVisibilityAction, List list9, DivSize width) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(fontSize, "fontSize");
        Intrinsics.m151744j(fontSizeUnit, "fontSizeUnit");
        Intrinsics.m151744j(fontWeight, "fontWeight");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(hintColor, "hintColor");
        Intrinsics.m151744j(letterSpacing, "letterSpacing");
        Intrinsics.m151744j(options, "options");
        Intrinsics.m151744j(textColor, "textColor");
        Intrinsics.m151744j(valueVariable, "valueVariable");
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
        this.fontFamily = expression4;
        this.fontSize = fontSize;
        this.fontSizeUnit = fontSizeUnit;
        this.fontWeight = fontWeight;
        this.fontWeightValue = expression5;
        this.height = height;
        this.hintColor = hintColor;
        this.hintText = expression6;
        this.id = str;
        this.layoutProvider = divLayoutProvider;
        this.letterSpacing = letterSpacing;
        this.lineHeight = expression7;
        this.margins = divEdgeInsets;
        this.options = options;
        this.paddings = divEdgeInsets2;
        this.reuseId = expression8;
        this.rowSpan = expression9;
        this.selectedActions = list4;
        this.textColor = textColor;
        this.tooltips = list5;
        this.transform = divTransform;
        this.transitionChange = divChangeTransition;
        this.transitionIn = divAppearanceTransition;
        this.transitionOut = divAppearanceTransition2;
        this.transitionTriggers = list6;
        this.valueVariable = valueVariable;
        this.variableTriggers = list7;
        this.variables = list8;
        this.visibility = visibility;
        this.visibilityAction = divVisibilityAction;
        this.visibilityActions = list9;
        this.width = width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final boolean m127737J(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final boolean m127738K(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final boolean m127739L(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final boolean m127740M(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final boolean m127741N(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final boolean m127742O(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final boolean m127743P(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final boolean m127744Q(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ DivSelect m127768p0(DivSelect divSelect, DivAccessibility divAccessibility, Expression expression, Expression expression2, Expression expression3, List list, DivBorder divBorder, Expression expression4, List list2, List list3, DivFocus divFocus, Expression expression5, Expression expression6, Expression expression7, Expression expression8, Expression expression9, DivSize divSize, Expression expression10, Expression expression11, String str, DivLayoutProvider divLayoutProvider, Expression expression12, Expression expression13, DivEdgeInsets divEdgeInsets, List list4, DivEdgeInsets divEdgeInsets2, Expression expression14, Expression expression15, List list5, Expression expression16, List list6, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list7, String str2, List list8, List list9, Expression expression17, DivVisibilityAction divVisibilityAction, List list10, DivSize divSize2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        DivAccessibility accessibility = (i3 & 1) != 0 ? divSelect.getAccessibility() : divAccessibility;
        Expression alignmentHorizontal = (i3 & 2) != 0 ? divSelect.getAlignmentHorizontal() : expression;
        Expression alignmentVertical = (i3 & 4) != 0 ? divSelect.getAlignmentVertical() : expression2;
        Expression alpha = (i3 & 8) != 0 ? divSelect.getAlpha() : expression3;
        List background = (i3 & 16) != 0 ? divSelect.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : list;
        DivBorder border = (i3 & 32) != 0 ? divSelect.getBorder() : divBorder;
        Expression columnSpan = (i3 & 64) != 0 ? divSelect.getColumnSpan() : expression4;
        List disappearActions = (i3 & 128) != 0 ? divSelect.getDisappearActions() : list2;
        List extensions = (i3 & 256) != 0 ? divSelect.getExtensions() : list3;
        DivFocus focus = (i3 & 512) != 0 ? divSelect.getFocus() : divFocus;
        Expression expression18 = (i3 & 1024) != 0 ? divSelect.fontFamily : expression5;
        Expression expression19 = (i3 & C13781a.f101803n) != 0 ? divSelect.fontSize : expression6;
        Expression expression20 = (i3 & 4096) != 0 ? divSelect.fontSizeUnit : expression7;
        Expression expression21 = (i3 & Segment.SIZE) != 0 ? divSelect.fontWeight : expression8;
        Expression expression22 = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divSelect.fontWeightValue : expression9;
        DivSize height = (i3 & 32768) != 0 ? divSelect.getHeight() : divSize;
        Expression expression23 = expression22;
        Expression expression24 = (i3 & 65536) != 0 ? divSelect.hintColor : expression10;
        Expression expression25 = (i3 & 131072) != 0 ? divSelect.hintText : expression11;
        String id = (i3 & 262144) != 0 ? divSelect.getId() : str;
        DivLayoutProvider layoutProvider = (i3 & 524288) != 0 ? divSelect.getLayoutProvider() : divLayoutProvider;
        Expression expression26 = expression25;
        Expression expression27 = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divSelect.letterSpacing : expression12;
        Expression expression28 = (i3 & 2097152) != 0 ? divSelect.lineHeight : expression13;
        DivEdgeInsets margins = (i3 & 4194304) != 0 ? divSelect.getMargins() : divEdgeInsets;
        Expression expression29 = expression28;
        List list11 = (i3 & 8388608) != 0 ? divSelect.options : list4;
        return divSelect.m127769o0(accessibility, alignmentHorizontal, alignmentVertical, alpha, background, border, columnSpan, disappearActions, extensions, focus, expression18, expression19, expression20, expression21, expression23, height, expression24, expression26, id, layoutProvider, expression27, expression29, margins, list11, (i3 & 16777216) != 0 ? divSelect.getPaddings() : divEdgeInsets2, (i3 & 33554432) != 0 ? divSelect.getReuseId() : expression14, (i3 & 67108864) != 0 ? divSelect.getRowSpan() : expression15, (i3 & 134217728) != 0 ? divSelect.getSelectedActions() : list5, (i3 & DriveFile.MODE_READ_ONLY) != 0 ? divSelect.textColor : expression16, (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? divSelect.getTooltips() : list6, (i3 & 1073741824) != 0 ? divSelect.getTransform() : divTransform, (i3 & Integer.MIN_VALUE) != 0 ? divSelect.getTransitionChange() : divChangeTransition, (i4 & 1) != 0 ? divSelect.getTransitionIn() : divAppearanceTransition, (i4 & 2) != 0 ? divSelect.getTransitionOut() : divAppearanceTransition2, (i4 & 4) != 0 ? divSelect.getTransitionTriggers() : list7, (i4 & 8) != 0 ? divSelect.valueVariable : str2, (i4 & 16) != 0 ? divSelect.getVariableTriggers() : list8, (i4 & 32) != 0 ? divSelect.getVariables() : list9, (i4 & 64) != 0 ? divSelect.getVisibility() : expression17, (i4 & 128) != 0 ? divSelect.getVisibilityAction() : divVisibilityAction, (i4 & 256) != 0 ? divSelect.getVisibilityActions() : list10, (i4 & 512) != 0 ? divSelect.getWidth() : divSize2);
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
        int iMo122799c11 = i5 + (focus != null ? focus.mo122799c() : 0);
        Expression expression = this.fontFamily;
        int iHashCode5 = iMo122799c11 + (expression != null ? expression.hashCode() : 0) + this.fontSize.hashCode() + this.fontSizeUnit.hashCode() + this.fontWeight.hashCode();
        Expression expression2 = this.fontWeightValue;
        int iHashCode6 = iHashCode5 + (expression2 != null ? expression2.hashCode() : 0) + getHeight().mo122799c() + this.hintColor.hashCode();
        Expression expression3 = this.hintText;
        int iHashCode7 = iHashCode6 + (expression3 != null ? expression3.hashCode() : 0);
        String id = getId();
        int iHashCode8 = iHashCode7 + (id != null ? id.hashCode() : 0);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        int iMo122799c12 = iHashCode8 + (layoutProvider != null ? layoutProvider.mo122799c() : 0) + this.letterSpacing.hashCode();
        Expression expression4 = this.lineHeight;
        int iHashCode9 = iMo122799c12 + (expression4 != null ? expression4.hashCode() : 0);
        DivEdgeInsets margins = getMargins();
        int iMo122799c13 = iHashCode9 + (margins != null ? margins.mo122799c() : 0);
        Iterator it4 = this.options.iterator();
        int iMo122799c14 = 0;
        while (it4.hasNext()) {
            iMo122799c14 += ((Option) it4.next()).mo122799c();
        }
        int i6 = iMo122799c13 + iMo122799c14;
        DivEdgeInsets paddings = getPaddings();
        int iMo122799c15 = i6 + (paddings != null ? paddings.mo122799c() : 0);
        Expression reuseId = getReuseId();
        int iHashCode10 = iMo122799c15 + (reuseId != null ? reuseId.hashCode() : 0);
        Expression rowSpan = getRowSpan();
        int iHashCode11 = iHashCode10 + (rowSpan != null ? rowSpan.hashCode() : 0);
        List selectedActions = getSelectedActions();
        if (selectedActions != null) {
            Iterator it5 = selectedActions.iterator();
            iMo122799c4 = 0;
            while (it5.hasNext()) {
                iMo122799c4 += ((DivAction) it5.next()).mo122799c();
            }
        } else {
            iMo122799c4 = 0;
        }
        int iHashCode12 = iHashCode11 + iMo122799c4 + this.textColor.hashCode();
        List tooltips = getTooltips();
        if (tooltips != null) {
            Iterator it6 = tooltips.iterator();
            iMo122799c5 = 0;
            while (it6.hasNext()) {
                iMo122799c5 += ((DivTooltip) it6.next()).mo122799c();
            }
        } else {
            iMo122799c5 = 0;
        }
        int i7 = iHashCode12 + iMo122799c5;
        DivTransform transform = getTransform();
        int iMo122799c16 = i7 + (transform != null ? transform.mo122799c() : 0);
        DivChangeTransition transitionChange = getTransitionChange();
        int iMo122799c17 = iMo122799c16 + (transitionChange != null ? transitionChange.mo122799c() : 0);
        DivAppearanceTransition transitionIn = getTransitionIn();
        int iMo122799c18 = iMo122799c17 + (transitionIn != null ? transitionIn.mo122799c() : 0);
        DivAppearanceTransition transitionOut = getTransitionOut();
        int iMo122799c19 = iMo122799c18 + (transitionOut != null ? transitionOut.mo122799c() : 0);
        List transitionTriggers = getTransitionTriggers();
        int iHashCode13 = iMo122799c19 + (transitionTriggers != null ? transitionTriggers.hashCode() : 0) + this.valueVariable.hashCode();
        List variableTriggers = getVariableTriggers();
        if (variableTriggers != null) {
            Iterator it7 = variableTriggers.iterator();
            iMo122799c6 = 0;
            while (it7.hasNext()) {
                iMo122799c6 += ((DivTrigger) it7.next()).mo122799c();
            }
        } else {
            iMo122799c6 = 0;
        }
        int i8 = iHashCode13 + iMo122799c6;
        List variables = getVariables();
        if (variables != null) {
            Iterator it8 = variables.iterator();
            iMo122799c7 = 0;
            while (it8.hasNext()) {
                iMo122799c7 += ((DivVariable) it8.next()).mo122799c();
            }
        } else {
            iMo122799c7 = 0;
        }
        int iHashCode14 = i8 + iMo122799c7 + getVisibility().hashCode();
        DivVisibilityAction visibilityAction = getVisibilityAction();
        int iMo122799c20 = iHashCode14 + (visibilityAction != null ? visibilityAction.mo122799c() : 0);
        List visibilityActions = getVisibilityActions();
        if (visibilityActions != null) {
            Iterator it9 = visibilityActions.iterator();
            while (it9.hasNext()) {
                iMo122799c8 += ((DivVisibilityAction) it9.next()).mo122799c();
            }
        }
        int iMo122799c21 = iMo122799c20 + iMo122799c8 + getWidth().mo122799c();
        this._hash = Integer.valueOf(iMo122799c21);
        return iMo122799c21;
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

    /* JADX INFO: renamed from: o0 */
    public DivSelect m127769o0(DivAccessibility accessibility, Expression alignmentHorizontal, Expression alignmentVertical, Expression alpha, List background, DivBorder border, Expression columnSpan, List disappearActions, List extensions, DivFocus focus, Expression fontFamily, Expression fontSize, Expression fontSizeUnit, Expression fontWeight, Expression fontWeightValue, DivSize height, Expression hintColor, Expression hintText, String id, DivLayoutProvider layoutProvider, Expression letterSpacing, Expression lineHeight, DivEdgeInsets margins, List options, DivEdgeInsets paddings, Expression reuseId, Expression rowSpan, List selectedActions, Expression textColor, List tooltips, DivTransform transform, DivChangeTransition transitionChange, DivAppearanceTransition transitionIn, DivAppearanceTransition transitionOut, List transitionTriggers, String valueVariable, List variableTriggers, List variables, Expression visibility, DivVisibilityAction visibilityAction, List visibilityActions, DivSize width) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(fontSize, "fontSize");
        Intrinsics.m151744j(fontSizeUnit, "fontSizeUnit");
        Intrinsics.m151744j(fontWeight, "fontWeight");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(hintColor, "hintColor");
        Intrinsics.m151744j(letterSpacing, "letterSpacing");
        Intrinsics.m151744j(options, "options");
        Intrinsics.m151744j(textColor, "textColor");
        Intrinsics.m151744j(valueVariable, "valueVariable");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        return new DivSelect(accessibility, alignmentHorizontal, alignmentVertical, alpha, background, border, columnSpan, disappearActions, extensions, focus, fontFamily, fontSize, fontSizeUnit, fontWeight, fontWeightValue, height, hintColor, hintText, id, layoutProvider, letterSpacing, lineHeight, margins, options, paddings, reuseId, rowSpan, selectedActions, textColor, tooltips, transform, transitionChange, transitionIn, transitionOut, transitionTriggers, valueVariable, variableTriggers, variables, visibility, visibilityAction, visibilityActions, width);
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

    /* JADX INFO: renamed from: q0, reason: from getter */
    public List getVariableTriggers() {
        return this.variableTriggers;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: r, reason: from getter */
    public Expression getAlignmentVertical() {
        return this.alignmentVertical;
    }

    /* JADX INFO: renamed from: r0 */
    public /* synthetic */ int m127771r0() {
        return AbstractC28160c.m168074a(this);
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
        JsonParserKt.m123403j(jSONObject, "alignment_horizontal", getAlignmentHorizontal(), new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivSelect$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "alignment_vertical", getAlignmentVertical(), new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivSelect$writeToJSON$2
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
        JsonParserKt.m123402i(jSONObject, "font_family", this.fontFamily);
        JsonParserKt.m123402i(jSONObject, "font_size", this.fontSize);
        JsonParserKt.m123403j(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivSelect$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivSizeUnit v2) {
                Intrinsics.m151744j(v2, "v");
                return DivSizeUnit.INSTANCE.m128120b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivSelect$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivFontWeight v2) {
                Intrinsics.m151744j(v2, "v");
                return DivFontWeight.INSTANCE.m125905b(v2);
            }
        });
        JsonParserKt.m123402i(jSONObject, "font_weight_value", this.fontWeightValue);
        DivSize height = getHeight();
        if (height != null) {
            jSONObject.put("height", height.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, "hint_color", this.hintColor, ParsingConvertersKt.m123464b());
        JsonParserKt.m123402i(jSONObject, "hint_text", this.hintText);
        JsonParserKt.m123401h(jSONObject, "id", getId(), null, 4, null);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        if (layoutProvider != null) {
            jSONObject.put("layout_provider", layoutProvider.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "letter_spacing", this.letterSpacing);
        JsonParserKt.m123402i(jSONObject, "line_height", this.lineHeight);
        DivEdgeInsets margins = getMargins();
        if (margins != null) {
            jSONObject.put("margins", margins.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "options", this.options);
        DivEdgeInsets paddings = getPaddings();
        if (paddings != null) {
            jSONObject.put("paddings", paddings.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "reuse_id", getReuseId());
        JsonParserKt.m123402i(jSONObject, "row_span", getRowSpan());
        JsonParserKt.m123399f(jSONObject, "selected_actions", getSelectedActions());
        JsonParserKt.m123403j(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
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
        JsonParserKt.m123400g(jSONObject, "transition_triggers", getTransitionTriggers(), new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivSelect$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "select", null, 4, null);
        JsonParserKt.m123401h(jSONObject, "value_variable", this.valueVariable, null, 4, null);
        JsonParserKt.m123399f(jSONObject, "variable_triggers", getVariableTriggers());
        JsonParserKt.m123399f(jSONObject, "variables", getVariables());
        JsonParserKt.m123403j(jSONObject, "visibility", getVisibility(), new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivSelect$writeToJSON$6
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
