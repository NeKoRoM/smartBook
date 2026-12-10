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
@Metadata(m150670d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bX\b\u0016\u0018\u0000 ¨\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002©\u0001B·\u0005\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010%\u001a\u00020$\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010)\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0006\u0012\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011\u0012\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0006\u0012\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0006\u0012\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0006\u0012\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u0011\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010?\u0012\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010\u0011\u0012\f\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u0011\u0012\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\u0006\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L\u0012\u0010\b\u0002\u0010N\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010\u0011\u0012\b\b\u0002\u0010O\u001a\u00020$¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020.H\u0016¢\u0006\u0004\bU\u0010VJ¿\u0005\u0010W\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00062\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00112\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\n\b\u0002\u0010,\u001a\u0004\u0018\u00010)2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00062\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00062\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00062\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00062\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00112\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010?2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u00112\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u00112\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010\u00112\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u00112\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\u00062\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L2\u0010\b\u0002\u0010N\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010\u00112\b\b\u0002\u0010O\u001a\u00020$H\u0016¢\u0006\u0004\bW\u0010XR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010^\u001a\u0004\ba\u0010`R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bb\u0010^\u001a\u0004\bY\u0010`R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010^R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\b]\u0010hR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001c\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bm\u0010gR\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bn\u0010^\u001a\u0004\be\u0010`R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010g\u001a\u0004\bo\u0010hR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001c\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\br\u0010gR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\bs\u0010g\u001a\u0004\bt\u0010hR\u001c\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010gR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001a\u0010%\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010y\u001a\u0004\bz\u0010{R\u001c\u0010&\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010q\u001a\u0004\b|\u0010}R\u001d\u0010(\u001a\u0004\u0018\u00010'8\u0016X\u0096\u0004¢\u0006\r\n\u0004\bw\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001e\u0010*\u001a\u0004\u0018\u00010)8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b[\u0010\u0081\u0001\u001a\u0005\bi\u0010\u0082\u0001R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010^R \u0010,\u001a\u0004\u0018\u00010)8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0081\u0001\u001a\u0006\b\u0083\u0001\u0010\u0082\u0001R\u001d\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010gR\u0017\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0085\u0001R\u001b\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010^R\u001d\u00101\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010^R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010^R\u001d\u00103\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010gR#\u00104\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0089\u0001\u0010^\u001a\u0004\bn\u0010`R#\u00105\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008a\u0001\u0010^\u001a\u0004\bm\u0010`R\u001b\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00068\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010^R$\u00108\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010g\u001a\u0005\b\u0084\u0001\u0010hR#\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008d\u0001\u0010g\u001a\u0004\bp\u0010hR\u001f\u0010<\u001a\u0004\u0018\u00010;8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0005\bb\u0010\u0090\u0001R\u001f\u0010>\u001a\u0004\u0018\u00010=8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0005\bs\u0010\u0093\u0001R \u0010@\u001a\u0004\u0018\u00010?8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0087\u0001\u0010\u0096\u0001R\u001f\u0010A\u001a\u0004\u0018\u00010?8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0097\u0001\u0010\u0095\u0001\u001a\u0005\br\u0010\u0096\u0001R#\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0098\u0001\u0010g\u001a\u0004\bu\u0010hR$\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010g\u001a\u0005\b\u009a\u0001\u0010hR#\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u009b\u0001\u0010g\u001a\u0004\bf\u0010hR\u001b\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u00118\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010gR\"\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\u00068\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010^\u001a\u0005\b\u009e\u0001\u0010`R \u0010M\u001a\u0004\u0018\u00010L8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b\u0086\u0001\u0010¡\u0001R#\u0010N\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\r\n\u0005\b¢\u0001\u0010g\u001a\u0004\bc\u0010hR\u001c\u0010O\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b£\u0001\u0010y\u001a\u0005\b¤\u0001\u0010{R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010R8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001¨\u0006ª\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivVideo;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "alignmentVertical", "", "alpha", "Lcom/yandex/div2/DivAspect;", "aspect", "", "autostart", "", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivBorder;", "border", "Lcom/yandex/div2/DivAction;", "bufferingActions", "", "columnSpan", "Lcom/yandex/div2/DivDisappearAction;", "disappearActions", "", "elapsedTimeVariable", "endActions", "Lcom/yandex/div2/DivExtension;", "extensions", "fatalActions", "Lcom/yandex/div2/DivFocus;", "focus", "Lcom/yandex/div2/DivSize;", "height", "id", "Lcom/yandex/div2/DivLayoutProvider;", "layoutProvider", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "muted", "paddings", "pauseActions", "Lorg/json/JSONObject;", "playerSettingsPayload", "preloadRequired", "preview", "repeatable", "resumeActions", "reuseId", "rowSpan", "Lcom/yandex/div2/DivVideoScale;", "scale", "selectedActions", "Lcom/yandex/div2/DivTooltip;", "tooltips", "Lcom/yandex/div2/DivTransform;", "transform", "Lcom/yandex/div2/DivChangeTransition;", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransition;", "transitionIn", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", "Lcom/yandex/div2/DivTrigger;", "variableTriggers", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div2/DivVideoSource;", "videoSources", "Lcom/yandex/div2/DivVisibility;", "visibility", "Lcom/yandex/div2/DivVisibilityAction;", "visibilityAction", "visibilityActions", "width", "<init>", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAspect;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lorg/json/JSONObject;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)V", "", "c", "()I", "u", "()Lorg/json/JSONObject;", "d0", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAspect;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lorg/json/JSONObject;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivVideo;", "a", "Lcom/yandex/div2/DivAccessibility;", "t", "()Lcom/yandex/div2/DivAccessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/json/expressions/Expression;", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Lcom/yandex/div2/DivAspect;", "f", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lcom/yandex/div2/DivBorder;", "A", "()Lcom/yandex/div2/DivBorder;", "i", "j", "o", "l", "Ljava/lang/String;", "m", C13832nb.f102296q, CampaignEx.JSON_KEY_AD_Q, TtmlNode.TAG_P, "Lcom/yandex/div2/DivFocus;", "s", "()Lcom/yandex/div2/DivFocus;", "Lcom/yandex/div2/DivSize;", "getHeight", "()Lcom/yandex/div2/DivSize;", "getId", "()Ljava/lang/String;", "Lcom/yandex/div2/DivLayoutProvider;", "x", "()Lcom/yandex/div2/DivLayoutProvider;", "Lcom/yandex/div2/DivEdgeInsets;", "()Lcom/yandex/div2/DivEdgeInsets;", "v", "w", "Lorg/json/JSONObject;", "y", "z", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "Lcom/yandex/div2/DivTransform;", "()Lcom/yandex/div2/DivTransform;", "I", "Lcom/yandex/div2/DivChangeTransition;", "()Lcom/yandex/div2/DivChangeTransition;", "J", "Lcom/yandex/div2/DivAppearanceTransition;", "()Lcom/yandex/div2/DivAppearanceTransition;", "K", "L", "M", "f0", "N", "O", "P", "getVisibility", "Q", "Lcom/yandex/div2/DivVisibilityAction;", "()Lcom/yandex/div2/DivVisibilityAction;", "R", "S", "getWidth", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Integer;", "_hash", "U", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivVideo implements JSONSerializable, Hashable, DivBase {

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: V */
    private static final Expression f143916V;

    /* JADX INFO: renamed from: W */
    private static final Expression f143917W;

    /* JADX INFO: renamed from: X */
    private static final DivSize.WrapContent f143918X;

    /* JADX INFO: renamed from: Y */
    private static final Expression f143919Y;

    /* JADX INFO: renamed from: Z */
    private static final Expression f143920Z;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f143921a0;

    /* JADX INFO: renamed from: b0 */
    private static final Expression f143922b0;

    /* JADX INFO: renamed from: c0 */
    private static final Expression f143923c0;

    /* JADX INFO: renamed from: d0 */
    private static final DivSize.MatchParent f143924d0;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f143925e0;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f143926f0;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f143927g0;

    /* JADX INFO: renamed from: h0 */
    private static final TypeHelper f143928h0;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f143929i0;

    /* JADX INFO: renamed from: j0 */
    private static final ValueValidator f143930j0;

    /* JADX INFO: renamed from: k0 */
    private static final ValueValidator f143931k0;

    /* JADX INFO: renamed from: l0 */
    private static final ListValidator f143932l0;

    /* JADX INFO: renamed from: m0 */
    private static final ListValidator f143933m0;

    /* JADX INFO: renamed from: n0 */
    private static final Function2 f143934n0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Expression repeatable;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final List resumeActions;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Expression reuseId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Expression rowSpan;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Expression scale;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final List selectedActions;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final List tooltips;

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
    public final List videoSources;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final Expression visibility;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final DivVisibilityAction visibilityAction;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final List visibilityActions;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final DivSize width;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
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
    public final DivAspect aspect;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Expression autostart;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List background;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final DivBorder border;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List bufferingActions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Expression columnSpan;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final List disappearActions;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String elapsedTimeVariable;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final List endActions;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final List extensions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final List fatalActions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DivFocus focus;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DivSize height;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final DivLayoutProvider layoutProvider;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final DivEdgeInsets margins;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Expression muted;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final DivEdgeInsets paddings;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final List pauseActions;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final JSONObject playerSettingsPayload;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Expression preloadRequired;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Expression preview;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010)R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\"R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020-0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u000eR\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, m150671d2 = {"Lcom/yandex/div2/DivVideo$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivVideo;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivVideo;", "Lcom/yandex/div/json/expressions/Expression;", "", "ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "AUTOSTART_DEFAULT_VALUE", "", "COLUMN_SPAN_VALIDATOR", "Lcom/yandex/div2/DivSize$WrapContent;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "MUTED_DEFAULT_VALUE", "PRELOAD_REQUIRED_DEFAULT_VALUE", "REPEATABLE_DEFAULT_VALUE", "ROW_SPAN_VALIDATOR", "Lcom/yandex/div2/DivVideoScale;", "SCALE_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div2/DivTransitionTrigger;", "TRANSITION_TRIGGERS_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "TYPE_HELPER_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentVertical;", "TYPE_HELPER_ALIGNMENT_VERTICAL", "TYPE_HELPER_SCALE", "Lcom/yandex/div2/DivVisibility;", "TYPE_HELPER_VISIBILITY", "Lcom/yandex/div2/DivVideoSource;", "VIDEO_SOURCES_VALIDATOR", "VISIBILITY_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "WIDTH_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivVideo m129524a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivAccessibility divAccessibility = (DivAccessibility) JsonParser.m123345C(json, "accessibility", DivAccessibility.INSTANCE.m124609b(), logger, env);
            Expression expressionM123355M = JsonParser.m123355M(json, "alignment_horizontal", DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, DivVideo.f143925e0);
            Expression expressionM123355M2 = JsonParser.m123355M(json, "alignment_vertical", DivAlignmentVertical.INSTANCE.m124794a(), logger, env, DivVideo.f143926f0);
            Expression expressionM123354L = JsonParser.m123354L(json, "alpha", ParsingConvertersKt.m123465c(), DivVideo.f143929i0, logger, env, DivVideo.f143916V, TypeHelpersKt.f135654d);
            if (expressionM123354L == null) {
                expressionM123354L = DivVideo.f143916V;
            }
            Expression expression = expressionM123354L;
            DivAspect divAspect = (DivAspect) JsonParser.m123345C(json, "aspect", DivAspect.INSTANCE.m124902b(), logger, env);
            Function1 function1M123463a = ParsingConvertersKt.m123463a();
            Expression expression2 = DivVideo.f143917W;
            TypeHelper typeHelper = TypeHelpersKt.f135651a;
            Expression expressionM123356N = JsonParser.m123356N(json, "autostart", function1M123463a, logger, env, expression2, typeHelper);
            if (expressionM123356N == null) {
                expressionM123356N = DivVideo.f143917W;
            }
            Expression expression3 = expressionM123356N;
            List listM123362T = JsonParser.m123362T(json, C23480G2.f163257g, DivBackground.INSTANCE.m124916b(), logger, env);
            DivBorder divBorder = (DivBorder) JsonParser.m123345C(json, "border", DivBorder.INSTANCE.m124987b(), logger, env);
            DivAction.Companion companion = DivAction.INSTANCE;
            List listM123362T2 = JsonParser.m123362T(json, "buffering_actions", companion.m124647b(), logger, env);
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivVideo.f143930j0;
            TypeHelper typeHelper2 = TypeHelpersKt.f135652b;
            Expression expressionM123353K = JsonParser.m123353K(json, "column_span", function1M123466d, valueValidator, logger, env, typeHelper2);
            List listM123362T3 = JsonParser.m123362T(json, "disappear_actions", DivDisappearAction.INSTANCE.m125563b(), logger, env);
            String str = (String) JsonParser.m123347E(json, "elapsed_time_variable", logger, env);
            List listM123362T4 = JsonParser.m123362T(json, "end_actions", companion.m124647b(), logger, env);
            List listM123362T5 = JsonParser.m123362T(json, "extensions", DivExtension.INSTANCE.m125703b(), logger, env);
            List listM123362T6 = JsonParser.m123362T(json, "fatal_actions", companion.m124647b(), logger, env);
            DivFocus divFocus = (DivFocus) JsonParser.m123345C(json, "focus", DivFocus.INSTANCE.m125877b(), logger, env);
            DivSize.Companion companion2 = DivSize.INSTANCE;
            DivSize divSize = (DivSize) JsonParser.m123345C(json, "height", companion2.m128100b(), logger, env);
            if (divSize == null) {
                divSize = DivVideo.f143918X;
            }
            DivSize divSize2 = divSize;
            Intrinsics.m151743i(divSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
            String str2 = (String) JsonParser.m123347E(json, "id", logger, env);
            DivLayoutProvider divLayoutProvider = (DivLayoutProvider) JsonParser.m123345C(json, "layout_provider", DivLayoutProvider.INSTANCE.m127068b(), logger, env);
            DivEdgeInsets.Companion companion3 = DivEdgeInsets.INSTANCE;
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", companion3.m125648b(), logger, env);
            Expression expressionM123356N2 = JsonParser.m123356N(json, "muted", ParsingConvertersKt.m123463a(), logger, env, DivVideo.f143919Y, typeHelper);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivVideo.f143919Y;
            }
            Expression expression4 = expressionM123356N2;
            DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", companion3.m125648b(), logger, env);
            List listM123362T7 = JsonParser.m123362T(json, "pause_actions", companion.m124647b(), logger, env);
            JSONObject jSONObject = (JSONObject) JsonParser.m123347E(json, "player_settings_payload", logger, env);
            Expression expressionM123356N3 = JsonParser.m123356N(json, "preload_required", ParsingConvertersKt.m123463a(), logger, env, DivVideo.f143920Z, typeHelper);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivVideo.f143920Z;
            }
            Expression expression5 = expressionM123356N3;
            TypeHelper typeHelper3 = TypeHelpersKt.f135653c;
            Expression expressionM123352J = JsonParser.m123352J(json, "preview", logger, env, typeHelper3);
            Expression expressionM123356N4 = JsonParser.m123356N(json, "repeatable", ParsingConvertersKt.m123463a(), logger, env, DivVideo.f143921a0, typeHelper);
            if (expressionM123356N4 == null) {
                expressionM123356N4 = DivVideo.f143921a0;
            }
            Expression expression6 = expressionM123356N4;
            List listM123362T8 = JsonParser.m123362T(json, "resume_actions", companion.m124647b(), logger, env);
            Expression expressionM123352J2 = JsonParser.m123352J(json, "reuse_id", logger, env, typeHelper3);
            Expression expressionM123353K2 = JsonParser.m123353K(json, "row_span", ParsingConvertersKt.m123466d(), DivVideo.f143931k0, logger, env, typeHelper2);
            Expression expressionM123356N5 = JsonParser.m123356N(json, "scale", DivVideoScale.INSTANCE.m129538a(), logger, env, DivVideo.f143922b0, DivVideo.f143927g0);
            if (expressionM123356N5 == null) {
                expressionM123356N5 = DivVideo.f143922b0;
            }
            Expression expression7 = expressionM123356N5;
            List listM123362T9 = JsonParser.m123362T(json, "selected_actions", companion.m124647b(), logger, env);
            List listM123362T10 = JsonParser.m123362T(json, "tooltips", DivTooltip.INSTANCE.m129346b(), logger, env);
            DivTransform divTransform = (DivTransform) JsonParser.m123345C(json, "transform", DivTransform.INSTANCE.m129380b(), logger, env);
            DivChangeTransition divChangeTransition = (DivChangeTransition) JsonParser.m123345C(json, "transition_change", DivChangeTransition.INSTANCE.m125061b(), logger, env);
            DivAppearanceTransition.Companion companion4 = DivAppearanceTransition.INSTANCE;
            DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_in", companion4.m124879b(), logger, env);
            DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_out", companion4.m124879b(), logger, env);
            List listM123359Q = JsonParser.m123359Q(json, "transition_triggers", DivTransitionTrigger.INSTANCE.m129400a(), DivVideo.f143932l0, logger, env);
            List listM123362T11 = JsonParser.m123362T(json, "variable_triggers", DivTrigger.INSTANCE.m129410b(), logger, env);
            List listM123362T12 = JsonParser.m123362T(json, "variables", DivVariable.INSTANCE.m129469b(), logger, env);
            List listM123344B = JsonParser.m123344B(json, "video_sources", DivVideoSource.INSTANCE.m129543b(), DivVideo.f143933m0, logger, env);
            Intrinsics.m151743i(listM123344B, "readList(json, \"video_so…S_VALIDATOR, logger, env)");
            Expression expressionM123356N6 = JsonParser.m123356N(json, "visibility", DivVisibility.INSTANCE.m129679a(), logger, env, DivVideo.f143923c0, DivVideo.f143928h0);
            if (expressionM123356N6 == null) {
                expressionM123356N6 = DivVideo.f143923c0;
            }
            DivVisibilityAction.Companion companion5 = DivVisibilityAction.INSTANCE;
            DivVisibilityAction divVisibilityAction = (DivVisibilityAction) JsonParser.m123345C(json, "visibility_action", companion5.m129697b(), logger, env);
            List listM123362T13 = JsonParser.m123362T(json, "visibility_actions", companion5.m129697b(), logger, env);
            DivSize divSize3 = (DivSize) JsonParser.m123345C(json, "width", companion2.m128100b(), logger, env);
            if (divSize3 == null) {
                divSize3 = DivVideo.f143924d0;
            }
            Intrinsics.m151743i(divSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
            return new DivVideo(divAccessibility, expressionM123355M, expressionM123355M2, expression, divAspect, expression3, listM123362T, divBorder, listM123362T2, expressionM123353K, listM123362T3, str, listM123362T4, listM123362T5, listM123362T6, divFocus, divSize2, str2, divLayoutProvider, divEdgeInsets, expression4, divEdgeInsets2, listM123362T7, jSONObject, expression5, expressionM123352J, expression6, listM123362T8, expressionM123352J2, expressionM123353K2, expression7, listM123362T9, listM123362T10, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123359Q, listM123362T11, listM123362T12, listM123344B, expressionM123356N6, divVisibilityAction, listM123362T13, divSize3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f143916V = companion.m124188a(Double.valueOf(1.0d));
        Boolean bool = Boolean.FALSE;
        f143917W = companion.m124188a(bool);
        f143918X = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f143919Y = companion.m124188a(bool);
        f143920Z = companion.m124188a(bool);
        f143921a0 = companion.m124188a(bool);
        f143922b0 = companion.m124188a(DivVideoScale.FIT);
        f143923c0 = companion.m124188a(DivVisibility.VISIBLE);
        f143924d0 = new DivSize.MatchParent(new DivMatchParentSize(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f143925e0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivVideo$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f143926f0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivVideo$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f143927g0 = companion2.m123481a(ArraysKt.m150994p0(DivVideoScale.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivVideo$Companion$TYPE_HELPER_SCALE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVideoScale);
            }
        });
        f143928h0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivVideo$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f143929i0 = new ValueValidator() { // from class: com.yandex.div2.ei
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideo.m129497G(((Double) obj).doubleValue());
            }
        };
        f143930j0 = new ValueValidator() { // from class: com.yandex.div2.fi
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideo.m129498H(((Long) obj).longValue());
            }
        };
        f143931k0 = new ValueValidator() { // from class: com.yandex.div2.gi
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideo.m129499I(((Long) obj).longValue());
            }
        };
        f143932l0 = new ListValidator() { // from class: com.yandex.div2.hi
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivVideo.m129500J(list);
            }
        };
        f143933m0 = new ListValidator() { // from class: com.yandex.div2.ii
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivVideo.m129501K(list);
            }
        };
        f143934n0 = new Function2<ParsingEnvironment, JSONObject, DivVideo>() { // from class: com.yandex.div2.DivVideo$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVideo invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivVideo.INSTANCE.m129524a(env, it);
            }
        };
    }

    public DivVideo(DivAccessibility divAccessibility, Expression expression, Expression expression2, Expression alpha, DivAspect divAspect, Expression autostart, List list, DivBorder divBorder, List list2, Expression expression3, List list3, String str, List list4, List list5, List list6, DivFocus divFocus, DivSize height, String str2, DivLayoutProvider divLayoutProvider, DivEdgeInsets divEdgeInsets, Expression muted, DivEdgeInsets divEdgeInsets2, List list7, JSONObject jSONObject, Expression preloadRequired, Expression expression4, Expression repeatable, List list8, Expression expression5, Expression expression6, Expression scale, List list9, List list10, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list11, List list12, List list13, List videoSources, Expression visibility, DivVisibilityAction divVisibilityAction, List list14, DivSize width) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(autostart, "autostart");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(muted, "muted");
        Intrinsics.m151744j(preloadRequired, "preloadRequired");
        Intrinsics.m151744j(repeatable, "repeatable");
        Intrinsics.m151744j(scale, "scale");
        Intrinsics.m151744j(videoSources, "videoSources");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        this.accessibility = divAccessibility;
        this.alignmentHorizontal = expression;
        this.alignmentVertical = expression2;
        this.alpha = alpha;
        this.aspect = divAspect;
        this.autostart = autostart;
        this.background = list;
        this.border = divBorder;
        this.bufferingActions = list2;
        this.columnSpan = expression3;
        this.disappearActions = list3;
        this.elapsedTimeVariable = str;
        this.endActions = list4;
        this.extensions = list5;
        this.fatalActions = list6;
        this.focus = divFocus;
        this.height = height;
        this.id = str2;
        this.layoutProvider = divLayoutProvider;
        this.margins = divEdgeInsets;
        this.muted = muted;
        this.paddings = divEdgeInsets2;
        this.pauseActions = list7;
        this.playerSettingsPayload = jSONObject;
        this.preloadRequired = preloadRequired;
        this.preview = expression4;
        this.repeatable = repeatable;
        this.resumeActions = list8;
        this.reuseId = expression5;
        this.rowSpan = expression6;
        this.scale = scale;
        this.selectedActions = list9;
        this.tooltips = list10;
        this.transform = divTransform;
        this.transitionChange = divChangeTransition;
        this.transitionIn = divAppearanceTransition;
        this.transitionOut = divAppearanceTransition2;
        this.transitionTriggers = list11;
        this.variableTriggers = list12;
        this.variables = list13;
        this.videoSources = videoSources;
        this.visibility = visibility;
        this.visibilityAction = divVisibilityAction;
        this.visibilityActions = list14;
        this.width = width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final boolean m129497G(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m129498H(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final boolean m129499I(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final boolean m129500J(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final boolean m129501K(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ DivVideo m129520e0(DivVideo divVideo, DivAccessibility divAccessibility, Expression expression, Expression expression2, Expression expression3, DivAspect divAspect, Expression expression4, List list, DivBorder divBorder, List list2, Expression expression5, List list3, String str, List list4, List list5, List list6, DivFocus divFocus, DivSize divSize, String str2, DivLayoutProvider divLayoutProvider, DivEdgeInsets divEdgeInsets, Expression expression6, DivEdgeInsets divEdgeInsets2, List list7, JSONObject jSONObject, Expression expression7, Expression expression8, Expression expression9, List list8, Expression expression10, Expression expression11, Expression expression12, List list9, List list10, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list11, List list12, List list13, List list14, Expression expression13, DivVisibilityAction divVisibilityAction, List list15, DivSize divSize2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        DivAccessibility accessibility = (i3 & 1) != 0 ? divVideo.getAccessibility() : divAccessibility;
        Expression alignmentHorizontal = (i3 & 2) != 0 ? divVideo.getAlignmentHorizontal() : expression;
        Expression alignmentVertical = (i3 & 4) != 0 ? divVideo.getAlignmentVertical() : expression2;
        Expression alpha = (i3 & 8) != 0 ? divVideo.getAlpha() : expression3;
        DivAspect divAspect2 = (i3 & 16) != 0 ? divVideo.aspect : divAspect;
        Expression expression14 = (i3 & 32) != 0 ? divVideo.autostart : expression4;
        List background = (i3 & 64) != 0 ? divVideo.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : list;
        DivBorder border = (i3 & 128) != 0 ? divVideo.getBorder() : divBorder;
        List list16 = (i3 & 256) != 0 ? divVideo.bufferingActions : list2;
        Expression columnSpan = (i3 & 512) != 0 ? divVideo.getColumnSpan() : expression5;
        List disappearActions = (i3 & 1024) != 0 ? divVideo.getDisappearActions() : list3;
        String str3 = (i3 & C13781a.f101803n) != 0 ? divVideo.elapsedTimeVariable : str;
        List list17 = (i3 & 4096) != 0 ? divVideo.endActions : list4;
        List extensions = (i3 & Segment.SIZE) != 0 ? divVideo.getExtensions() : list5;
        List list18 = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divVideo.fatalActions : list6;
        DivFocus focus = (i3 & 32768) != 0 ? divVideo.getFocus() : divFocus;
        DivSize height = (i3 & 65536) != 0 ? divVideo.getHeight() : divSize;
        String id = (i3 & 131072) != 0 ? divVideo.getId() : str2;
        DivLayoutProvider layoutProvider = (i3 & 262144) != 0 ? divVideo.getLayoutProvider() : divLayoutProvider;
        DivEdgeInsets margins = (i3 & 524288) != 0 ? divVideo.getMargins() : divEdgeInsets;
        List list19 = list18;
        Expression expression15 = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divVideo.muted : expression6;
        DivEdgeInsets paddings = (i3 & 2097152) != 0 ? divVideo.getPaddings() : divEdgeInsets2;
        Expression expression16 = expression15;
        List list20 = (i3 & 4194304) != 0 ? divVideo.pauseActions : list7;
        JSONObject jSONObject2 = (i3 & 8388608) != 0 ? divVideo.playerSettingsPayload : jSONObject;
        Expression expression17 = (i3 & 16777216) != 0 ? divVideo.preloadRequired : expression7;
        Expression expression18 = (i3 & 33554432) != 0 ? divVideo.preview : expression8;
        Expression expression19 = (i3 & 67108864) != 0 ? divVideo.repeatable : expression9;
        List list21 = (i3 & 134217728) != 0 ? divVideo.resumeActions : list8;
        return divVideo.m129521d0(accessibility, alignmentHorizontal, alignmentVertical, alpha, divAspect2, expression14, background, border, list16, columnSpan, disappearActions, str3, list17, extensions, list19, focus, height, id, layoutProvider, margins, expression16, paddings, list20, jSONObject2, expression17, expression18, expression19, list21, (i3 & DriveFile.MODE_READ_ONLY) != 0 ? divVideo.getReuseId() : expression10, (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? divVideo.getRowSpan() : expression11, (i3 & 1073741824) != 0 ? divVideo.scale : expression12, (i3 & Integer.MIN_VALUE) != 0 ? divVideo.getSelectedActions() : list9, (i4 & 1) != 0 ? divVideo.getTooltips() : list10, (i4 & 2) != 0 ? divVideo.getTransform() : divTransform, (i4 & 4) != 0 ? divVideo.getTransitionChange() : divChangeTransition, (i4 & 8) != 0 ? divVideo.getTransitionIn() : divAppearanceTransition, (i4 & 16) != 0 ? divVideo.getTransitionOut() : divAppearanceTransition2, (i4 & 32) != 0 ? divVideo.getTransitionTriggers() : list11, (i4 & 64) != 0 ? divVideo.getVariableTriggers() : list12, (i4 & 128) != 0 ? divVideo.getVariables() : list13, (i4 & 256) != 0 ? divVideo.videoSources : list14, (i4 & 512) != 0 ? divVideo.getVisibility() : expression13, (i4 & 1024) != 0 ? divVideo.getVisibilityAction() : divVisibilityAction, (i4 & C13781a.f101803n) != 0 ? divVideo.getVisibilityActions() : list15, (i4 & 4096) != 0 ? divVideo.getWidth() : divSize2);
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
        int iMo122799c8;
        int iMo122799c9;
        int iMo122799c10;
        int iMo122799c11;
        int iMo122799c12;
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode();
        DivAccessibility accessibility = getAccessibility();
        int iMo122799c13 = 0;
        int iMo122799c14 = iHashCode + (accessibility != null ? accessibility.mo122799c() : 0);
        Expression alignmentHorizontal = getAlignmentHorizontal();
        int iHashCode2 = iMo122799c14 + (alignmentHorizontal != null ? alignmentHorizontal.hashCode() : 0);
        Expression alignmentVertical = getAlignmentVertical();
        int iHashCode3 = iHashCode2 + (alignmentVertical != null ? alignmentVertical.hashCode() : 0) + getAlpha().hashCode();
        DivAspect divAspect = this.aspect;
        int iMo122799c15 = iHashCode3 + (divAspect != null ? divAspect.mo122799c() : 0) + this.autostart.hashCode();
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
        int i3 = iMo122799c15 + iMo122799c;
        DivBorder border = getBorder();
        int iMo122799c16 = i3 + (border != null ? border.mo122799c() : 0);
        List list = this.bufferingActions;
        if (list != null) {
            Iterator it2 = list.iterator();
            iMo122799c2 = 0;
            while (it2.hasNext()) {
                iMo122799c2 += ((DivAction) it2.next()).mo122799c();
            }
        } else {
            iMo122799c2 = 0;
        }
        int i4 = iMo122799c16 + iMo122799c2;
        Expression columnSpan = getColumnSpan();
        int iHashCode4 = i4 + (columnSpan != null ? columnSpan.hashCode() : 0);
        List disappearActions = getDisappearActions();
        if (disappearActions != null) {
            Iterator it3 = disappearActions.iterator();
            iMo122799c3 = 0;
            while (it3.hasNext()) {
                iMo122799c3 += ((DivDisappearAction) it3.next()).mo122799c();
            }
        } else {
            iMo122799c3 = 0;
        }
        int i5 = iHashCode4 + iMo122799c3;
        String str = this.elapsedTimeVariable;
        int iHashCode5 = i5 + (str != null ? str.hashCode() : 0);
        List list2 = this.endActions;
        if (list2 != null) {
            Iterator it4 = list2.iterator();
            iMo122799c4 = 0;
            while (it4.hasNext()) {
                iMo122799c4 += ((DivAction) it4.next()).mo122799c();
            }
        } else {
            iMo122799c4 = 0;
        }
        int i6 = iHashCode5 + iMo122799c4;
        List extensions = getExtensions();
        if (extensions != null) {
            Iterator it5 = extensions.iterator();
            iMo122799c5 = 0;
            while (it5.hasNext()) {
                iMo122799c5 += ((DivExtension) it5.next()).mo122799c();
            }
        } else {
            iMo122799c5 = 0;
        }
        int i7 = i6 + iMo122799c5;
        List list3 = this.fatalActions;
        if (list3 != null) {
            Iterator it6 = list3.iterator();
            iMo122799c6 = 0;
            while (it6.hasNext()) {
                iMo122799c6 += ((DivAction) it6.next()).mo122799c();
            }
        } else {
            iMo122799c6 = 0;
        }
        int i8 = i7 + iMo122799c6;
        DivFocus focus = getFocus();
        int iMo122799c17 = i8 + (focus != null ? focus.mo122799c() : 0) + getHeight().mo122799c();
        String id = getId();
        int iHashCode6 = iMo122799c17 + (id != null ? id.hashCode() : 0);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        int iMo122799c18 = iHashCode6 + (layoutProvider != null ? layoutProvider.mo122799c() : 0);
        DivEdgeInsets margins = getMargins();
        int iMo122799c19 = iMo122799c18 + (margins != null ? margins.mo122799c() : 0) + this.muted.hashCode();
        DivEdgeInsets paddings = getPaddings();
        int iMo122799c20 = iMo122799c19 + (paddings != null ? paddings.mo122799c() : 0);
        List list4 = this.pauseActions;
        if (list4 != null) {
            Iterator it7 = list4.iterator();
            iMo122799c7 = 0;
            while (it7.hasNext()) {
                iMo122799c7 += ((DivAction) it7.next()).mo122799c();
            }
        } else {
            iMo122799c7 = 0;
        }
        int i9 = iMo122799c20 + iMo122799c7;
        JSONObject jSONObject = this.playerSettingsPayload;
        int iHashCode7 = i9 + (jSONObject != null ? jSONObject.hashCode() : 0) + this.preloadRequired.hashCode();
        Expression expression = this.preview;
        int iHashCode8 = iHashCode7 + (expression != null ? expression.hashCode() : 0) + this.repeatable.hashCode();
        List list5 = this.resumeActions;
        if (list5 != null) {
            Iterator it8 = list5.iterator();
            iMo122799c8 = 0;
            while (it8.hasNext()) {
                iMo122799c8 += ((DivAction) it8.next()).mo122799c();
            }
        } else {
            iMo122799c8 = 0;
        }
        int i10 = iHashCode8 + iMo122799c8;
        Expression reuseId = getReuseId();
        int iHashCode9 = i10 + (reuseId != null ? reuseId.hashCode() : 0);
        Expression rowSpan = getRowSpan();
        int iHashCode10 = iHashCode9 + (rowSpan != null ? rowSpan.hashCode() : 0) + this.scale.hashCode();
        List selectedActions = getSelectedActions();
        if (selectedActions != null) {
            Iterator it9 = selectedActions.iterator();
            iMo122799c9 = 0;
            while (it9.hasNext()) {
                iMo122799c9 += ((DivAction) it9.next()).mo122799c();
            }
        } else {
            iMo122799c9 = 0;
        }
        int i11 = iHashCode10 + iMo122799c9;
        List tooltips = getTooltips();
        if (tooltips != null) {
            Iterator it10 = tooltips.iterator();
            iMo122799c10 = 0;
            while (it10.hasNext()) {
                iMo122799c10 += ((DivTooltip) it10.next()).mo122799c();
            }
        } else {
            iMo122799c10 = 0;
        }
        int i12 = i11 + iMo122799c10;
        DivTransform transform = getTransform();
        int iMo122799c21 = i12 + (transform != null ? transform.mo122799c() : 0);
        DivChangeTransition transitionChange = getTransitionChange();
        int iMo122799c22 = iMo122799c21 + (transitionChange != null ? transitionChange.mo122799c() : 0);
        DivAppearanceTransition transitionIn = getTransitionIn();
        int iMo122799c23 = iMo122799c22 + (transitionIn != null ? transitionIn.mo122799c() : 0);
        DivAppearanceTransition transitionOut = getTransitionOut();
        int iMo122799c24 = iMo122799c23 + (transitionOut != null ? transitionOut.mo122799c() : 0);
        List transitionTriggers = getTransitionTriggers();
        int iHashCode11 = iMo122799c24 + (transitionTriggers != null ? transitionTriggers.hashCode() : 0);
        List variableTriggers = getVariableTriggers();
        if (variableTriggers != null) {
            Iterator it11 = variableTriggers.iterator();
            iMo122799c11 = 0;
            while (it11.hasNext()) {
                iMo122799c11 += ((DivTrigger) it11.next()).mo122799c();
            }
        } else {
            iMo122799c11 = 0;
        }
        int i13 = iHashCode11 + iMo122799c11;
        List variables = getVariables();
        if (variables != null) {
            Iterator it12 = variables.iterator();
            iMo122799c12 = 0;
            while (it12.hasNext()) {
                iMo122799c12 += ((DivVariable) it12.next()).mo122799c();
            }
        } else {
            iMo122799c12 = 0;
        }
        int i14 = i13 + iMo122799c12;
        Iterator it13 = this.videoSources.iterator();
        int iMo122799c25 = 0;
        while (it13.hasNext()) {
            iMo122799c25 += ((DivVideoSource) it13.next()).mo122799c();
        }
        int iHashCode12 = i14 + iMo122799c25 + getVisibility().hashCode();
        DivVisibilityAction visibilityAction = getVisibilityAction();
        int iMo122799c26 = iHashCode12 + (visibilityAction != null ? visibilityAction.mo122799c() : 0);
        List visibilityActions = getVisibilityActions();
        if (visibilityActions != null) {
            Iterator it14 = visibilityActions.iterator();
            while (it14.hasNext()) {
                iMo122799c13 += ((DivVisibilityAction) it14.next()).mo122799c();
            }
        }
        int iMo122799c27 = iMo122799c26 + iMo122799c13 + getWidth().mo122799c();
        this._hash = Integer.valueOf(iMo122799c27);
        return iMo122799c27;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: d, reason: from getter */
    public DivTransform getTransform() {
        return this.transform;
    }

    /* JADX INFO: renamed from: d0 */
    public DivVideo m129521d0(DivAccessibility accessibility, Expression alignmentHorizontal, Expression alignmentVertical, Expression alpha, DivAspect aspect, Expression autostart, List background, DivBorder border, List bufferingActions, Expression columnSpan, List disappearActions, String elapsedTimeVariable, List endActions, List extensions, List fatalActions, DivFocus focus, DivSize height, String id, DivLayoutProvider layoutProvider, DivEdgeInsets margins, Expression muted, DivEdgeInsets paddings, List pauseActions, JSONObject playerSettingsPayload, Expression preloadRequired, Expression preview, Expression repeatable, List resumeActions, Expression reuseId, Expression rowSpan, Expression scale, List selectedActions, List tooltips, DivTransform transform, DivChangeTransition transitionChange, DivAppearanceTransition transitionIn, DivAppearanceTransition transitionOut, List transitionTriggers, List variableTriggers, List variables, List videoSources, Expression visibility, DivVisibilityAction visibilityAction, List visibilityActions, DivSize width) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(autostart, "autostart");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(muted, "muted");
        Intrinsics.m151744j(preloadRequired, "preloadRequired");
        Intrinsics.m151744j(repeatable, "repeatable");
        Intrinsics.m151744j(scale, "scale");
        Intrinsics.m151744j(videoSources, "videoSources");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        return new DivVideo(accessibility, alignmentHorizontal, alignmentVertical, alpha, aspect, autostart, background, border, bufferingActions, columnSpan, disappearActions, elapsedTimeVariable, endActions, extensions, fatalActions, focus, height, id, layoutProvider, margins, muted, paddings, pauseActions, playerSettingsPayload, preloadRequired, preview, repeatable, resumeActions, reuseId, rowSpan, scale, selectedActions, tooltips, transform, transitionChange, transitionIn, transitionOut, transitionTriggers, variableTriggers, variables, videoSources, visibility, visibilityAction, visibilityActions, width);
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

    /* JADX INFO: renamed from: f0, reason: from getter */
    public List getVariableTriggers() {
        return this.variableTriggers;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: g, reason: from getter */
    public List getVariables() {
        return this.variables;
    }

    /* JADX INFO: renamed from: g0 */
    public /* synthetic */ int m129523g0() {
        return AbstractC28160c.m168074a(this);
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
        JsonParserKt.m123403j(jSONObject, "alignment_horizontal", getAlignmentHorizontal(), new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivVideo$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "alignment_vertical", getAlignmentVertical(), new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivVideo$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonParserKt.m123402i(jSONObject, "alpha", getAlpha());
        DivAspect divAspect = this.aspect;
        if (divAspect != null) {
            jSONObject.put("aspect", divAspect.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "autostart", this.autostart);
        JsonParserKt.m123399f(jSONObject, C23480G2.f163257g, getIo.appmetrica.analytics.impl.G2.g java.lang.String());
        DivBorder border = getBorder();
        if (border != null) {
            jSONObject.put("border", border.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "buffering_actions", this.bufferingActions);
        JsonParserKt.m123402i(jSONObject, "column_span", getColumnSpan());
        JsonParserKt.m123399f(jSONObject, "disappear_actions", getDisappearActions());
        JsonParserKt.m123401h(jSONObject, "elapsed_time_variable", this.elapsedTimeVariable, null, 4, null);
        JsonParserKt.m123399f(jSONObject, "end_actions", this.endActions);
        JsonParserKt.m123399f(jSONObject, "extensions", getExtensions());
        JsonParserKt.m123399f(jSONObject, "fatal_actions", this.fatalActions);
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
        JsonParserKt.m123402i(jSONObject, "muted", this.muted);
        DivEdgeInsets paddings = getPaddings();
        if (paddings != null) {
            jSONObject.put("paddings", paddings.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "pause_actions", this.pauseActions);
        JsonParserKt.m123401h(jSONObject, "player_settings_payload", this.playerSettingsPayload, null, 4, null);
        JsonParserKt.m123402i(jSONObject, "preload_required", this.preloadRequired);
        JsonParserKt.m123402i(jSONObject, "preview", this.preview);
        JsonParserKt.m123402i(jSONObject, "repeatable", this.repeatable);
        JsonParserKt.m123399f(jSONObject, "resume_actions", this.resumeActions);
        JsonParserKt.m123402i(jSONObject, "reuse_id", getReuseId());
        JsonParserKt.m123402i(jSONObject, "row_span", getRowSpan());
        JsonParserKt.m123403j(jSONObject, "scale", this.scale, new Function1<DivVideoScale, String>() { // from class: com.yandex.div2.DivVideo$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivVideoScale v2) {
                Intrinsics.m151744j(v2, "v");
                return DivVideoScale.INSTANCE.m129539b(v2);
            }
        });
        JsonParserKt.m123399f(jSONObject, "selected_actions", getSelectedActions());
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
        JsonParserKt.m123400g(jSONObject, "transition_triggers", getTransitionTriggers(), new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivVideo$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "video", null, 4, null);
        JsonParserKt.m123399f(jSONObject, "variable_triggers", getVariableTriggers());
        JsonParserKt.m123399f(jSONObject, "variables", getVariables());
        JsonParserKt.m123399f(jSONObject, "video_sources", this.videoSources);
        JsonParserKt.m123403j(jSONObject, "visibility", getVisibility(), new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivVideo$writeToJSON$5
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
