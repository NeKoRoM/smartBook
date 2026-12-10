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

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bj\b\u0016\u0018\u0000 Í\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\bÎ\u0001Ï\u0001Ð\u0001Ñ\u0001B\u009b\u0007\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\f\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f\u0012\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\f\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\f\u0012\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\f\u0012\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\b\b\u0002\u00100\u001a\u00020/\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010&\u0012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\n\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u000109\u0012\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\n\u0012\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f\u0012\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\f\u0012\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\u000e\b\u0002\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\f\u0012\f\u0010F\u001a\b\u0012\u0004\u0012\u00020&0\f\u0012\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020$0\f\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L\u0012\u0010\b\u0002\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\n\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010P\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010R\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010T\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010T\u0012\u0010\b\u0002\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010\n\u0012\u000e\b\u0002\u0010Y\u001a\b\u0012\u0004\u0012\u00020D0\f\u0012\u0010\b\u0002\u0010[\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010\n\u0012\u0010\b\u0002\u0010]\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010\n\u0012\u000e\b\u0002\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\f\u0012\n\b\u0002\u0010a\u001a\u0004\u0018\u00010`\u0012\u0010\b\u0002\u0010b\u001a\n\u0012\u0004\u0012\u00020`\u0018\u00010\n\u0012\b\b\u0002\u0010c\u001a\u00020/¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020$H\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u00020hH\u0016¢\u0006\u0004\bi\u0010jJ£\u0007\u0010k\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\f2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\f2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\f2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\f2\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f2\b\b\u0002\u00100\u001a\u00020/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010&2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\n2\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f2\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f2\n\b\u0002\u0010=\u001a\u0004\u0018\u0001092\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\n2\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f2\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u000e\b\u0002\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\f2\u000e\b\u0002\u0010F\u001a\b\u0012\u0004\u0012\u00020&0\f2\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020$0\f2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L2\u0010\b\u0002\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\n2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010P2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010R2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010T2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010T2\u0010\b\u0002\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010\n2\u000e\b\u0002\u0010Y\u001a\b\u0012\u0004\u0012\u00020D0\f2\u0010\b\u0002\u0010[\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010\n2\u0010\b\u0002\u0010]\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010\n2\u000e\b\u0002\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\f2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010`2\u0010\b\u0002\u0010b\u001a\n\u0012\u0004\u0012\u00020`\u0018\u00010\n2\b\b\u0002\u0010c\u001a\u00020/H\u0016¢\u0006\u0004\bk\u0010lR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u0010sR\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bz\u0010w\u001a\u0004\b{\u0010yR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b|\u0010w\u001a\u0004\bm\u0010yR\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b}\u0010wR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b~\u0010u\u001a\u0004\bq\u0010\u007fR \u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010w\u001a\u0004\bz\u0010yR$\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010u\u001a\u0005\b\u0085\u0001\u0010\u007fR\u001d\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010uR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R$\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010u\u001a\u0005\b\u0089\u0001\u0010\u007fR \u0010#\u001a\u0004\u0018\u00010\"8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001d\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010wR\u001c\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010wR\u001d\u0010(\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010wR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010wR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010wR\u001b\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010wR\u001d\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010wR\u001e\u00100\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R \u00101\u001a\u0004\u0018\u00010&8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001d\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010uR \u00105\u001a\u0004\u0018\u0001048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0099\u0001\u001a\u0006\b\u0090\u0001\u0010\u009a\u0001R\u001b\u00106\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010wR\u001d\u00107\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010wR\u001d\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010uR\u001f\u0010:\u001a\u0004\u0018\u0001098\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0005\b}\u0010 \u0001R\u001d\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010wR\u001d\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¢\u0001\u0010wR \u0010=\u001a\u0004\u0018\u0001098\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b£\u0001\u0010\u009f\u0001\u001a\u0006\b\u008e\u0001\u0010 \u0001R\u001d\u0010?\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¤\u0001\u0010uR$\u0010@\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b¥\u0001\u0010w\u001a\u0005\b\u0080\u0001\u0010yR#\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b¦\u0001\u0010w\u001a\u0004\b~\u0010yR\u001b\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b§\u0001\u0010wR$\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b¨\u0001\u0010u\u001a\u0005\b\u008f\u0001\u0010\u007fR\u001b\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b©\u0001\u0010wR\u001b\u0010F\u001a\b\u0012\u0004\u0012\u00020&0\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bª\u0001\u0010wR\u001b\u0010G\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b«\u0001\u0010wR\u001b\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¬\u0001\u0010wR\u001b\u0010I\u001a\b\u0012\u0004\u0012\u00020$0\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010wR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0006X\u0087\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R$\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b²\u0001\u0010u\u001a\u0005\b\u0084\u0001\u0010\u007fR\u001f\u0010Q\u001a\u0004\u0018\u00010P8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b³\u0001\u0010´\u0001\u001a\u0005\bt\u0010µ\u0001R \u0010S\u001a\u0004\u0018\u00010R8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b\u0087\u0001\u0010¸\u0001R \u0010U\u001a\u0004\u0018\u00010T8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b\u0098\u0001\u0010»\u0001R \u0010V\u001a\u0004\u0018\u00010T8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¼\u0001\u0010º\u0001\u001a\u0006\b\u0086\u0001\u0010»\u0001R$\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b½\u0001\u0010u\u001a\u0005\b\u008a\u0001\u0010\u007fR\u001b\u0010Y\u001a\b\u0012\u0004\u0012\u00020D0\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¾\u0001\u0010wR$\u0010[\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b¿\u0001\u0010u\u001a\u0005\bÀ\u0001\u0010\u007fR#\u0010]\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\bÁ\u0001\u0010u\u001a\u0004\b|\u0010\u007fR\"\u0010_\u001a\b\u0012\u0004\u0012\u00020^0\f8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\bÂ\u0001\u0010w\u001a\u0005\bÃ\u0001\u0010yR \u0010a\u001a\u0004\u0018\u00010`8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\b\u0094\u0001\u0010Æ\u0001R#\u0010b\u001a\n\u0012\u0004\u0012\u00020`\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\bÇ\u0001\u0010u\u001a\u0004\bv\u0010\u007fR\u001e\u0010c\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÈ\u0001\u0010\u0091\u0001\u001a\u0006\bÉ\u0001\u0010\u0093\u0001R\u001b\u0010Ì\u0001\u001a\u0004\u0018\u00010$8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001¨\u0006Ò\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivText;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "Lcom/yandex/div2/DivAction;", "action", "Lcom/yandex/div2/DivAnimation;", "actionAnimation", "", "actions", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "alignmentVertical", "", "alpha", "", "autoEllipsize", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivBorder;", "border", "", "columnSpan", "Lcom/yandex/div2/DivDisappearAction;", "disappearActions", "doubletapActions", "Lcom/yandex/div2/DivText$Ellipsis;", "ellipsis", "Lcom/yandex/div2/DivExtension;", "extensions", "Lcom/yandex/div2/DivFocus;", "focus", "", "focusedTextColor", "", TtmlNode.ATTR_TTS_FONT_FAMILY, "fontFeatureSettings", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "fontWeightValue", "Lcom/yandex/div2/DivSize;", "height", "id", "Lcom/yandex/div2/DivText$Image;", "images", "Lcom/yandex/div2/DivLayoutProvider;", "layoutProvider", "letterSpacing", "lineHeight", "longtapActions", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "maxLines", "minHiddenLines", "paddings", "Lcom/yandex/div2/DivText$Range;", "ranges", "reuseId", "rowSpan", "selectable", "selectedActions", "Lcom/yandex/div2/DivLineStyle;", "strike", "text", "textAlignmentHorizontal", "textAlignmentVertical", "textColor", "Lcom/yandex/div2/DivTextGradient;", "textGradient", "Lcom/yandex/div2/DivShadow;", "textShadow", "Lcom/yandex/div2/DivTooltip;", "tooltips", "Lcom/yandex/div2/DivTransform;", "transform", "Lcom/yandex/div2/DivChangeTransition;", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransition;", "transitionIn", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", TtmlNode.UNDERLINE, "Lcom/yandex/div2/DivTrigger;", "variableTriggers", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div2/DivVisibility;", "visibility", "Lcom/yandex/div2/DivVisibilityAction;", "visibilityAction", "visibilityActions", "width", "<init>", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div2/DivAction;Lcom/yandex/div2/DivAnimation;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivText$Ellipsis;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivSize;Ljava/lang/String;Ljava/util/List;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivTextGradient;Lcom/yandex/div2/DivShadow;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "A0", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div2/DivAction;Lcom/yandex/div2/DivAnimation;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivText$Ellipsis;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivSize;Ljava/lang/String;Ljava/util/List;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivTextGradient;Lcom/yandex/div2/DivShadow;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivText;", "a", "Lcom/yandex/div2/DivAccessibility;", "t", "()Lcom/yandex/div2/DivAccessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivAction;", "Lcom/yandex/div2/DivAnimation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "e", "Lcom/yandex/div/json/expressions/Expression;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/json/expressions/Expression;", "f", "r", "g", "h", "i", "()Ljava/util/List;", "j", "Lcom/yandex/div2/DivBorder;", "A", "()Lcom/yandex/div2/DivBorder;", "l", "o", "m", C13832nb.f102296q, "Lcom/yandex/div2/DivText$Ellipsis;", CampaignEx.JSON_KEY_AD_Q, TtmlNode.TAG_P, "Lcom/yandex/div2/DivFocus;", "s", "()Lcom/yandex/div2/DivFocus;", "v", "w", "x", "Lcom/yandex/div2/DivSize;", "getHeight", "()Lcom/yandex/div2/DivSize;", "y", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "z", "Lcom/yandex/div2/DivLayoutProvider;", "()Lcom/yandex/div2/DivLayoutProvider;", "B", "C", "D", "E", "Lcom/yandex/div2/DivEdgeInsets;", "()Lcom/yandex/div2/DivEdgeInsets;", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "Lcom/yandex/div2/DivTextGradient;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div2/DivShadow;", "U", "V", "Lcom/yandex/div2/DivTransform;", "()Lcom/yandex/div2/DivTransform;", "W", "Lcom/yandex/div2/DivChangeTransition;", "()Lcom/yandex/div2/DivChangeTransition;", "X", "Lcom/yandex/div2/DivAppearanceTransition;", "()Lcom/yandex/div2/DivAppearanceTransition;", "Y", "Z", "a0", "b0", "C0", "c0", "d0", "getVisibility", "e0", "Lcom/yandex/div2/DivVisibilityAction;", "()Lcom/yandex/div2/DivVisibilityAction;", "f0", "g0", "getWidth", "h0", "Ljava/lang/Integer;", "_hash", "i0", "Companion", "Ellipsis", "Image", Command.HTTP_HEADER_RANGE, "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivText implements JSONSerializable, Hashable, DivBase {

    /* JADX INFO: renamed from: A0 */
    private static final TypeHelper f143066A0;

    /* JADX INFO: renamed from: B0 */
    private static final TypeHelper f143067B0;

    /* JADX INFO: renamed from: C0 */
    private static final TypeHelper f143068C0;

    /* JADX INFO: renamed from: D0 */
    private static final TypeHelper f143069D0;

    /* JADX INFO: renamed from: E0 */
    private static final TypeHelper f143070E0;

    /* JADX INFO: renamed from: F0 */
    private static final TypeHelper f143071F0;

    /* JADX INFO: renamed from: G0 */
    private static final TypeHelper f143072G0;

    /* JADX INFO: renamed from: H0 */
    private static final ValueValidator f143073H0;

    /* JADX INFO: renamed from: I0 */
    private static final ValueValidator f143074I0;

    /* JADX INFO: renamed from: J0 */
    private static final ValueValidator f143075J0;

    /* JADX INFO: renamed from: K0 */
    private static final ValueValidator f143076K0;

    /* JADX INFO: renamed from: L0 */
    private static final ValueValidator f143077L0;

    /* JADX INFO: renamed from: M0 */
    private static final ValueValidator f143078M0;

    /* JADX INFO: renamed from: N0 */
    private static final ValueValidator f143079N0;

    /* JADX INFO: renamed from: O0 */
    private static final ValueValidator f143080O0;

    /* JADX INFO: renamed from: P0 */
    private static final ListValidator f143081P0;

    /* JADX INFO: renamed from: Q0 */
    private static final Function2 f143082Q0;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0 */
    private static final DivAnimation f143084j0;

    /* JADX INFO: renamed from: k0 */
    private static final Expression f143085k0;

    /* JADX INFO: renamed from: l0 */
    private static final Expression f143086l0;

    /* JADX INFO: renamed from: m0 */
    private static final Expression f143087m0;

    /* JADX INFO: renamed from: n0 */
    private static final Expression f143088n0;

    /* JADX INFO: renamed from: o0 */
    private static final DivSize.WrapContent f143089o0;

    /* JADX INFO: renamed from: p0 */
    private static final Expression f143090p0;

    /* JADX INFO: renamed from: q0 */
    private static final Expression f143091q0;

    /* JADX INFO: renamed from: r0 */
    private static final Expression f143092r0;

    /* JADX INFO: renamed from: s0 */
    private static final Expression f143093s0;

    /* JADX INFO: renamed from: t0 */
    private static final Expression f143094t0;

    /* JADX INFO: renamed from: u0 */
    private static final Expression f143095u0;

    /* JADX INFO: renamed from: v0 */
    private static final Expression f143096v0;

    /* JADX INFO: renamed from: w0 */
    private static final Expression f143097w0;

    /* JADX INFO: renamed from: x0 */
    private static final DivSize.MatchParent f143098x0;

    /* JADX INFO: renamed from: y0 */
    private static final TypeHelper f143099y0;

    /* JADX INFO: renamed from: z0 */
    private static final TypeHelper f143100z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final DivLayoutProvider layoutProvider;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Expression letterSpacing;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Expression lineHeight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final List longtapActions;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final DivEdgeInsets margins;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Expression maxLines;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Expression minHiddenLines;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final DivEdgeInsets paddings;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final List ranges;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final Expression reuseId;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final Expression rowSpan;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Expression selectable;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final List selectedActions;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Expression strike;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Expression text;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Expression textAlignmentHorizontal;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Expression textAlignmentVertical;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Expression textColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final DivTextGradient textGradient;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final DivShadow textShadow;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final List tooltips;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final DivTransform transform;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final DivChangeTransition transitionChange;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionIn;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionOut;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final List transitionTriggers;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivAccessibility accessibility;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public final Expression underline;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DivAction action;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private final List variableTriggers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DivAnimation actionAnimation;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private final List variables;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List actions;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private final Expression visibility;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Expression alignmentHorizontal;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private final DivVisibilityAction visibilityAction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Expression alignmentVertical;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private final List visibilityActions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Expression alpha;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private final DivSize width;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Expression autoEllipsize;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List background;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DivBorder border;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Expression columnSpan;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final List disappearActions;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final List doubletapActions;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Ellipsis ellipsis;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final List extensions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DivFocus focus;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Expression focusedTextColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Expression fontFamily;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Expression fontFeatureSettings;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Expression fontSize;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Expression fontSizeUnit;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Expression fontWeight;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Expression fontWeightValue;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final DivSize height;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final List images;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0014R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0014R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0014R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0011R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0011R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0011R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0011R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0011R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020*078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020,078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0018078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001b078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00109R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020(078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020*078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00109R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020,078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00109R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020(078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00109R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00109R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020(0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0011R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020A0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0011R\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, m150671d2 = {"Lcom/yandex/div2/DivText$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivText;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText;", "Lcom/yandex/div2/DivAnimation;", "ACTION_ANIMATION_DEFAULT_VALUE", "Lcom/yandex/div2/DivAnimation;", "Lcom/yandex/div/json/expressions/Expression;", "", "ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "COLUMN_SPAN_VALIDATOR", "FONT_SIZE_DEFAULT_VALUE", "Lcom/yandex/div2/DivSizeUnit;", "FONT_SIZE_UNIT_DEFAULT_VALUE", "FONT_SIZE_VALIDATOR", "Lcom/yandex/div2/DivFontWeight;", "FONT_WEIGHT_DEFAULT_VALUE", "FONT_WEIGHT_VALUE_VALIDATOR", "Lcom/yandex/div2/DivSize$WrapContent;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "LETTER_SPACING_DEFAULT_VALUE", "LINE_HEIGHT_VALIDATOR", "MAX_LINES_VALIDATOR", "MIN_HIDDEN_LINES_VALIDATOR", "ROW_SPAN_VALIDATOR", "", "SELECTABLE_DEFAULT_VALUE", "Lcom/yandex/div2/DivLineStyle;", "STRIKE_DEFAULT_VALUE", "Lcom/yandex/div2/DivAlignmentHorizontal;", "TEXT_ALIGNMENT_HORIZONTAL_DEFAULT_VALUE", "Lcom/yandex/div2/DivAlignmentVertical;", "TEXT_ALIGNMENT_VERTICAL_DEFAULT_VALUE", "", "TEXT_COLOR_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div2/DivTransitionTrigger;", "TRANSITION_TRIGGERS_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_ALIGNMENT_VERTICAL", "TYPE_HELPER_FONT_SIZE_UNIT", "TYPE_HELPER_FONT_WEIGHT", "TYPE_HELPER_STRIKE", "TYPE_HELPER_TEXT_ALIGNMENT_HORIZONTAL", "TYPE_HELPER_TEXT_ALIGNMENT_VERTICAL", "TYPE_HELPER_UNDERLINE", "Lcom/yandex/div2/DivVisibility;", "TYPE_HELPER_VISIBILITY", "UNDERLINE_DEFAULT_VALUE", "VISIBILITY_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "WIDTH_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivText m128917a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivAccessibility divAccessibility = (DivAccessibility) JsonParser.m123345C(json, "accessibility", DivAccessibility.INSTANCE.m124609b(), logger, env);
            DivAction.Companion companion = DivAction.INSTANCE;
            DivAction divAction = (DivAction) JsonParser.m123345C(json, "action", companion.m124647b(), logger, env);
            DivAnimation divAnimation = (DivAnimation) JsonParser.m123345C(json, "action_animation", DivAnimation.INSTANCE.m124812b(), logger, env);
            if (divAnimation == null) {
                divAnimation = DivText.f143084j0;
            }
            DivAnimation divAnimation2 = divAnimation;
            Intrinsics.m151743i(divAnimation2, "JsonParser.readOptional(…N_ANIMATION_DEFAULT_VALUE");
            List listM123362T = JsonParser.m123362T(json, "actions", companion.m124647b(), logger, env);
            DivAlignmentHorizontal.Companion companion2 = DivAlignmentHorizontal.INSTANCE;
            Expression expressionM123355M = JsonParser.m123355M(json, "alignment_horizontal", companion2.m124788a(), logger, env, DivText.f143099y0);
            DivAlignmentVertical.Companion companion3 = DivAlignmentVertical.INSTANCE;
            Expression expressionM123355M2 = JsonParser.m123355M(json, "alignment_vertical", companion3.m124794a(), logger, env, DivText.f143100z0);
            Function1 function1M123465c = ParsingConvertersKt.m123465c();
            ValueValidator valueValidator = DivText.f143073H0;
            Expression expression = DivText.f143085k0;
            TypeHelper typeHelper = TypeHelpersKt.f135654d;
            Expression expressionM123354L = JsonParser.m123354L(json, "alpha", function1M123465c, valueValidator, logger, env, expression, typeHelper);
            if (expressionM123354L == null) {
                expressionM123354L = DivText.f143085k0;
            }
            Expression expression2 = expressionM123354L;
            Function1 function1M123463a = ParsingConvertersKt.m123463a();
            TypeHelper typeHelper2 = TypeHelpersKt.f135651a;
            Expression expressionM123355M3 = JsonParser.m123355M(json, "auto_ellipsize", function1M123463a, logger, env, typeHelper2);
            List listM123362T2 = JsonParser.m123362T(json, C23480G2.f163257g, DivBackground.INSTANCE.m124916b(), logger, env);
            DivBorder divBorder = (DivBorder) JsonParser.m123345C(json, "border", DivBorder.INSTANCE.m124987b(), logger, env);
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator2 = DivText.f143074I0;
            TypeHelper typeHelper3 = TypeHelpersKt.f135652b;
            Expression expressionM123353K = JsonParser.m123353K(json, "column_span", function1M123466d, valueValidator2, logger, env, typeHelper3);
            List listM123362T3 = JsonParser.m123362T(json, "disappear_actions", DivDisappearAction.INSTANCE.m125563b(), logger, env);
            List listM123362T4 = JsonParser.m123362T(json, "doubletap_actions", companion.m124647b(), logger, env);
            Ellipsis ellipsis = (Ellipsis) JsonParser.m123345C(json, "ellipsis", Ellipsis.INSTANCE.m128930b(), logger, env);
            List listM123362T5 = JsonParser.m123362T(json, "extensions", DivExtension.INSTANCE.m125703b(), logger, env);
            DivFocus divFocus = (DivFocus) JsonParser.m123345C(json, "focus", DivFocus.INSTANCE.m125877b(), logger, env);
            Function1 function1M123467e = ParsingConvertersKt.m123467e();
            TypeHelper typeHelper4 = TypeHelpersKt.f135656f;
            Expression expressionM123355M4 = JsonParser.m123355M(json, "focused_text_color", function1M123467e, logger, env, typeHelper4);
            TypeHelper typeHelper5 = TypeHelpersKt.f135653c;
            Expression expressionM123352J = JsonParser.m123352J(json, "font_family", logger, env, typeHelper5);
            Expression expressionM123352J2 = JsonParser.m123352J(json, "font_feature_settings", logger, env, typeHelper5);
            Expression expressionM123354L2 = JsonParser.m123354L(json, "font_size", ParsingConvertersKt.m123466d(), DivText.f143075J0, logger, env, DivText.f143086l0, typeHelper3);
            if (expressionM123354L2 == null) {
                expressionM123354L2 = DivText.f143086l0;
            }
            Expression expression3 = expressionM123354L2;
            Expression expressionM123356N = JsonParser.m123356N(json, "font_size_unit", DivSizeUnit.INSTANCE.m128119a(), logger, env, DivText.f143087m0, DivText.f143066A0);
            if (expressionM123356N == null) {
                expressionM123356N = DivText.f143087m0;
            }
            Expression expression4 = expressionM123356N;
            Expression expressionM123356N2 = JsonParser.m123356N(json, "font_weight", DivFontWeight.INSTANCE.m125904a(), logger, env, DivText.f143088n0, DivText.f143067B0);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivText.f143088n0;
            }
            Expression expression5 = expressionM123356N2;
            Expression expressionM123353K2 = JsonParser.m123353K(json, "font_weight_value", ParsingConvertersKt.m123466d(), DivText.f143076K0, logger, env, typeHelper3);
            DivSize.Companion companion4 = DivSize.INSTANCE;
            DivSize divSize = (DivSize) JsonParser.m123345C(json, "height", companion4.m128100b(), logger, env);
            if (divSize == null) {
                divSize = DivText.f143089o0;
            }
            DivSize divSize2 = divSize;
            Intrinsics.m151743i(divSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
            String str = (String) JsonParser.m123347E(json, "id", logger, env);
            List listM123362T6 = JsonParser.m123362T(json, "images", Image.INSTANCE.m128954b(), logger, env);
            DivLayoutProvider divLayoutProvider = (DivLayoutProvider) JsonParser.m123345C(json, "layout_provider", DivLayoutProvider.INSTANCE.m127068b(), logger, env);
            Expression expressionM123356N3 = JsonParser.m123356N(json, "letter_spacing", ParsingConvertersKt.m123465c(), logger, env, DivText.f143090p0, typeHelper);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivText.f143090p0;
            }
            Expression expression6 = expressionM123356N3;
            Expression expressionM123353K3 = JsonParser.m123353K(json, "line_height", ParsingConvertersKt.m123466d(), DivText.f143077L0, logger, env, typeHelper3);
            List listM123362T7 = JsonParser.m123362T(json, "longtap_actions", companion.m124647b(), logger, env);
            DivEdgeInsets.Companion companion5 = DivEdgeInsets.INSTANCE;
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", companion5.m125648b(), logger, env);
            Expression expressionM123353K4 = JsonParser.m123353K(json, "max_lines", ParsingConvertersKt.m123466d(), DivText.f143078M0, logger, env, typeHelper3);
            Expression expressionM123353K5 = JsonParser.m123353K(json, "min_hidden_lines", ParsingConvertersKt.m123466d(), DivText.f143079N0, logger, env, typeHelper3);
            DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", companion5.m125648b(), logger, env);
            List listM123362T8 = JsonParser.m123362T(json, "ranges", Range.INSTANCE.m128983b(), logger, env);
            Expression expressionM123352J3 = JsonParser.m123352J(json, "reuse_id", logger, env, typeHelper5);
            Expression expressionM123353K6 = JsonParser.m123353K(json, "row_span", ParsingConvertersKt.m123466d(), DivText.f143080O0, logger, env, typeHelper3);
            Expression expressionM123356N4 = JsonParser.m123356N(json, "selectable", ParsingConvertersKt.m123463a(), logger, env, DivText.f143091q0, typeHelper2);
            if (expressionM123356N4 == null) {
                expressionM123356N4 = DivText.f143091q0;
            }
            Expression expression7 = expressionM123356N4;
            List listM123362T9 = JsonParser.m123362T(json, "selected_actions", companion.m124647b(), logger, env);
            DivLineStyle.Companion companion6 = DivLineStyle.INSTANCE;
            Expression expressionM123356N5 = JsonParser.m123356N(json, "strike", companion6.m127079a(), logger, env, DivText.f143092r0, DivText.f143068C0);
            if (expressionM123356N5 == null) {
                expressionM123356N5 = DivText.f143092r0;
            }
            Expression expression8 = expressionM123356N5;
            Expression expressionM123383u = JsonParser.m123383u(json, "text", logger, env, typeHelper5);
            Intrinsics.m151743i(expressionM123383u, "readExpression(json, \"te… env, TYPE_HELPER_STRING)");
            Expression expressionM123356N6 = JsonParser.m123356N(json, "text_alignment_horizontal", companion2.m124788a(), logger, env, DivText.f143093s0, DivText.f143069D0);
            if (expressionM123356N6 == null) {
                expressionM123356N6 = DivText.f143093s0;
            }
            Expression expression9 = expressionM123356N6;
            Expression expressionM123356N7 = JsonParser.m123356N(json, "text_alignment_vertical", companion3.m124794a(), logger, env, DivText.f143094t0, DivText.f143070E0);
            if (expressionM123356N7 == null) {
                expressionM123356N7 = DivText.f143094t0;
            }
            Expression expression10 = expressionM123356N7;
            Expression expressionM123356N8 = JsonParser.m123356N(json, "text_color", ParsingConvertersKt.m123467e(), logger, env, DivText.f143095u0, typeHelper4);
            if (expressionM123356N8 == null) {
                expressionM123356N8 = DivText.f143095u0;
            }
            Expression expression11 = expressionM123356N8;
            DivTextGradient divTextGradient = (DivTextGradient) JsonParser.m123345C(json, "text_gradient", DivTextGradient.INSTANCE.m129005b(), logger, env);
            DivShadow divShadow = (DivShadow) JsonParser.m123345C(json, "text_shadow", DivShadow.INSTANCE.m128050b(), logger, env);
            List listM123362T10 = JsonParser.m123362T(json, "tooltips", DivTooltip.INSTANCE.m129346b(), logger, env);
            DivTransform divTransform = (DivTransform) JsonParser.m123345C(json, "transform", DivTransform.INSTANCE.m129380b(), logger, env);
            DivChangeTransition divChangeTransition = (DivChangeTransition) JsonParser.m123345C(json, "transition_change", DivChangeTransition.INSTANCE.m125061b(), logger, env);
            DivAppearanceTransition.Companion companion7 = DivAppearanceTransition.INSTANCE;
            DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_in", companion7.m124879b(), logger, env);
            DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_out", companion7.m124879b(), logger, env);
            List listM123359Q = JsonParser.m123359Q(json, "transition_triggers", DivTransitionTrigger.INSTANCE.m129400a(), DivText.f143081P0, logger, env);
            Expression expressionM123356N9 = JsonParser.m123356N(json, TtmlNode.UNDERLINE, companion6.m127079a(), logger, env, DivText.f143096v0, DivText.f143071F0);
            if (expressionM123356N9 == null) {
                expressionM123356N9 = DivText.f143096v0;
            }
            Expression expression12 = expressionM123356N9;
            List listM123362T11 = JsonParser.m123362T(json, "variable_triggers", DivTrigger.INSTANCE.m129410b(), logger, env);
            List listM123362T12 = JsonParser.m123362T(json, "variables", DivVariable.INSTANCE.m129469b(), logger, env);
            Expression expressionM123356N10 = JsonParser.m123356N(json, "visibility", DivVisibility.INSTANCE.m129679a(), logger, env, DivText.f143097w0, DivText.f143072G0);
            if (expressionM123356N10 == null) {
                expressionM123356N10 = DivText.f143097w0;
            }
            DivVisibilityAction.Companion companion8 = DivVisibilityAction.INSTANCE;
            DivVisibilityAction divVisibilityAction = (DivVisibilityAction) JsonParser.m123345C(json, "visibility_action", companion8.m129697b(), logger, env);
            List listM123362T13 = JsonParser.m123362T(json, "visibility_actions", companion8.m129697b(), logger, env);
            DivSize divSize3 = (DivSize) JsonParser.m123345C(json, "width", companion4.m128100b(), logger, env);
            if (divSize3 == null) {
                divSize3 = DivText.f143098x0;
            }
            Intrinsics.m151743i(divSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
            return new DivText(divAccessibility, divAction, divAnimation2, listM123362T, expressionM123355M, expressionM123355M2, expression2, expressionM123355M3, listM123362T2, divBorder, expressionM123353K, listM123362T3, listM123362T4, ellipsis, listM123362T5, divFocus, expressionM123355M4, expressionM123352J, expressionM123352J2, expression3, expression4, expression5, expressionM123353K2, divSize2, str, listM123362T6, divLayoutProvider, expression6, expressionM123353K3, listM123362T7, divEdgeInsets, expressionM123353K4, expressionM123353K5, divEdgeInsets2, listM123362T8, expressionM123352J3, expressionM123353K6, expression7, listM123362T9, expression8, expressionM123383u, expression9, expression10, expression11, divTextGradient, divShadow, listM123362T10, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123359Q, expression12, listM123362T11, listM123362T12, expressionM123356N10, divVisibilityAction, listM123362T13, divSize3);
        }
    }

    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001eBM\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivText$Ellipsis;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "", "Lcom/yandex/div2/DivAction;", "actions", "Lcom/yandex/div2/DivText$Image;", "images", "Lcom/yandex/div2/DivText$Range;", "ranges", "Lcom/yandex/div/json/expressions/Expression;", "", "text", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/json/expressions/Expression;", "e", "Ljava/lang/Integer;", "_hash", "f", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class Ellipsis implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: g */
        private static final Function2 f143172g = new Function2<ParsingEnvironment, JSONObject, Ellipsis>() { // from class: com.yandex.div2.DivText$Ellipsis$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivText.Ellipsis invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivText.Ellipsis.INSTANCE.m128929a(env, it);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List actions;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List images;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final List ranges;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Expression text;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivText$Ellipsis$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivText$Ellipsis;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText$Ellipsis;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Ellipsis m128929a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                List listM123362T = JsonParser.m123362T(json, "actions", DivAction.INSTANCE.m124647b(), logger, env);
                List listM123362T2 = JsonParser.m123362T(json, "images", Image.INSTANCE.m128954b(), logger, env);
                List listM123362T3 = JsonParser.m123362T(json, "ranges", Range.INSTANCE.m128983b(), logger, env);
                Expression expressionM123383u = JsonParser.m123383u(json, "text", logger, env, TypeHelpersKt.f135653c);
                Intrinsics.m151743i(expressionM123383u, "readExpression(json, \"te… env, TYPE_HELPER_STRING)");
                return new Ellipsis(listM123362T, listM123362T2, listM123362T3, expressionM123383u);
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m128930b() {
                return Ellipsis.f143172g;
            }
        }

        public Ellipsis(List list, List list2, List list3, Expression text) {
            Intrinsics.m151744j(text, "text");
            this.actions = list;
            this.images = list2;
            this.ranges = list3;
            this.text = text;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            int iMo122799c;
            int iMo122799c2;
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode();
            List list = this.actions;
            int iMo122799c3 = 0;
            if (list != null) {
                Iterator it = list.iterator();
                iMo122799c = 0;
                while (it.hasNext()) {
                    iMo122799c += ((DivAction) it.next()).mo122799c();
                }
            } else {
                iMo122799c = 0;
            }
            int i3 = iHashCode + iMo122799c;
            List list2 = this.images;
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                iMo122799c2 = 0;
                while (it2.hasNext()) {
                    iMo122799c2 += ((Image) it2.next()).mo122799c();
                }
            } else {
                iMo122799c2 = 0;
            }
            int i4 = i3 + iMo122799c2;
            List list3 = this.ranges;
            if (list3 != null) {
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    iMo122799c3 += ((Range) it3.next()).mo122799c();
                }
            }
            int iHashCode2 = i4 + iMo122799c3 + this.text.hashCode();
            this._hash = Integer.valueOf(iHashCode2);
            return iHashCode2;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonParserKt.m123399f(jSONObject, "actions", this.actions);
            JsonParserKt.m123399f(jSONObject, "images", this.images);
            JsonParserKt.m123399f(jSONObject, "ranges", this.ranges);
            JsonParserKt.m123402i(jSONObject, "text", this.text);
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0002()Bw\b\u0007\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0018\u0010&\u001a\u0004\u0018\u00010\f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, m150671d2 = {"Lcom/yandex/div2/DivText$Image;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivText$Image$Accessibility;", "accessibility", "Lcom/yandex/div2/DivFixedSize;", "height", "Lcom/yandex/div/json/expressions/Expression;", "", "preloadRequired", "", "start", "", "tintColor", "Lcom/yandex/div2/DivBlendMode;", "tintMode", "Landroid/net/Uri;", "url", "width", "<init>", "(Lcom/yandex/div2/DivText$Image$Accessibility;Lcom/yandex/div2/DivFixedSize;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivFixedSize;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div2/DivText$Image$Accessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivFixedSize;", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "i", "Ljava/lang/Integer;", "_hash", "j", "Accessibility", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class Image implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: k */
        private static final DivFixedSize f143180k;

        /* JADX INFO: renamed from: l */
        private static final Expression f143181l;

        /* JADX INFO: renamed from: m */
        private static final Expression f143182m;

        /* JADX INFO: renamed from: n */
        private static final DivFixedSize f143183n;

        /* JADX INFO: renamed from: o */
        private static final TypeHelper f143184o;

        /* JADX INFO: renamed from: p */
        private static final ValueValidator f143185p;

        /* JADX INFO: renamed from: q */
        private static final Function2 f143186q;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Accessibility accessibility;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final DivFixedSize height;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Expression preloadRequired;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Expression start;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Expression tintColor;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Expression tintMode;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Expression url;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final DivFixedSize width;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0002\u0017\u0018B%\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div2/DivText$Image$Accessibility;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", "description", "Lcom/yandex/div2/DivText$Image$Accessibility$Type;", "type", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivText$Image$Accessibility$Type;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivText$Image$Accessibility$Type;", "Ljava/lang/Integer;", "_hash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "Type", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static class Accessibility implements JSONSerializable, Hashable {

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: e */
            private static final Type f143197e = Type.AUTO;

            /* JADX INFO: renamed from: f */
            private static final Function2 f143198f = new Function2<ParsingEnvironment, JSONObject, Accessibility>() { // from class: com.yandex.div2.DivText$Image$Accessibility$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivText.Image.Accessibility invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return DivText.Image.Accessibility.INSTANCE.m128943a(env, it);
                }
            };

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Expression description;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final Type type;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private Integer _hash;

            @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div2/DivText$Image$Accessibility$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivText$Image$Accessibility;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText$Image$Accessibility;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivText$Image$Accessibility$Type;", "TYPE_DEFAULT_VALUE", "Lcom/yandex/div2/DivText$Image$Accessibility$Type;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final Accessibility m128943a(ParsingEnvironment env, JSONObject json) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(json, "json");
                    ParsingErrorLogger logger = env.getLogger();
                    Expression expressionM123352J = JsonParser.m123352J(json, "description", logger, env, TypeHelpersKt.f135653c);
                    Type type = (Type) JsonParser.m123349G(json, "type", Type.INSTANCE.m128949a(), logger, env);
                    if (type == null) {
                        type = Accessibility.f143197e;
                    }
                    Intrinsics.m151743i(type, "JsonParser.readOptional(…nv) ?: TYPE_DEFAULT_VALUE");
                    return new Accessibility(expressionM123352J, type);
                }

                /* JADX INFO: renamed from: b */
                public final Function2 m128944b() {
                    return Accessibility.f143198f;
                }
            }

            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div2/DivText$Image$Accessibility$Type;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Converter", "f", "g", "h", "i", "j", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
            public enum Type {
                NONE("none"),
                BUTTON("button"),
                IMAGE("image"),
                TEXT("text"),
                AUTO("auto");


                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);

                /* JADX INFO: renamed from: d */
                private static final Function1 f143204d = new Function1<String, Type>() { // from class: com.yandex.div2.DivText$Image$Accessibility$Type$Converter$FROM_STRING$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DivText.Image.Accessibility.Type invoke(String string) {
                        Intrinsics.m151744j(string, "string");
                        DivText.Image.Accessibility.Type type = DivText.Image.Accessibility.Type.NONE;
                        if (Intrinsics.m151739e(string, type.value)) {
                            return type;
                        }
                        DivText.Image.Accessibility.Type type2 = DivText.Image.Accessibility.Type.BUTTON;
                        if (Intrinsics.m151739e(string, type2.value)) {
                            return type2;
                        }
                        DivText.Image.Accessibility.Type type3 = DivText.Image.Accessibility.Type.IMAGE;
                        if (Intrinsics.m151739e(string, type3.value)) {
                            return type3;
                        }
                        DivText.Image.Accessibility.Type type4 = DivText.Image.Accessibility.Type.TEXT;
                        if (Intrinsics.m151739e(string, type4.value)) {
                            return type4;
                        }
                        DivText.Image.Accessibility.Type type5 = DivText.Image.Accessibility.Type.AUTO;
                        if (Intrinsics.m151739e(string, type5.value)) {
                            return type5;
                        }
                        return null;
                    }
                };

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                private final String value;

                /* JADX INFO: renamed from: com.yandex.div2.DivText$Image$Accessibility$Type$Converter, reason: from kotlin metadata */
                /* JADX INFO: loaded from: classes6.dex */
                @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivText$Image$Accessibility$Type$Converter;", "", "<init>", "()V", "Lcom/yandex/div2/DivText$Image$Accessibility$Type;", "obj", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivText$Image$Accessibility$Type;)Ljava/lang/String;", "Lkotlin/Function1;", "FROM_STRING", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    /* JADX INFO: renamed from: a */
                    public final Function1 m128949a() {
                        return Type.f143204d;
                    }

                    /* JADX INFO: renamed from: b */
                    public final String m128950b(Type obj) {
                        Intrinsics.m151744j(obj, "obj");
                        return obj.value;
                    }
                }

                Type(String str) {
                    this.value = str;
                }
            }

            public Accessibility(Expression expression, Type type) {
                Intrinsics.m151744j(type, "type");
                this.description = expression;
                this.type = type;
            }

            @Override // com.yandex.div.data.Hashable
            /* JADX INFO: renamed from: c */
            public int mo122799c() {
                Integer num = this._hash;
                if (num != null) {
                    return num.intValue();
                }
                int iHashCode = Reflection.m151767b(getClass()).hashCode();
                Expression expression = this.description;
                int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0) + this.type.hashCode();
                this._hash = Integer.valueOf(iHashCode2);
                return iHashCode2;
            }

            @Override // com.yandex.div.json.JSONSerializable
            /* JADX INFO: renamed from: u */
            public JSONObject mo124139u() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JsonParserKt.m123402i(jSONObject, "description", this.description);
                JsonParserKt.m123398e(jSONObject, "type", this.type, new Function1<Type, Object>() { // from class: com.yandex.div2.DivText$Image$Accessibility$writeToJSON$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(DivText.Image.Accessibility.Type v2) {
                        Intrinsics.m151744j(v2, "v");
                        return DivText.Image.Accessibility.Type.INSTANCE.m128950b(v2);
                    }
                });
                return jSONObject;
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0012¨\u0006!"}, m150671d2 = {"Lcom/yandex/div2/DivText$Image$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivText$Image;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText$Image;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivFixedSize;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivFixedSize;", "Lcom/yandex/div/json/expressions/Expression;", "", "PRELOAD_REQUIRED_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "START_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "Lcom/yandex/div2/DivBlendMode;", "TINT_MODE_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_TINT_MODE", "Lcom/yandex/div/internal/parser/TypeHelper;", "WIDTH_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Image m128953a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                Accessibility accessibility = (Accessibility) JsonParser.m123345C(json, "accessibility", Accessibility.INSTANCE.m128944b(), logger, env);
                DivFixedSize.Companion companion = DivFixedSize.INSTANCE;
                DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, "height", companion.m125855b(), logger, env);
                if (divFixedSize == null) {
                    divFixedSize = Image.f143180k;
                }
                DivFixedSize divFixedSize2 = divFixedSize;
                Intrinsics.m151743i(divFixedSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
                Expression expressionM123356N = JsonParser.m123356N(json, "preload_required", ParsingConvertersKt.m123463a(), logger, env, Image.f143181l, TypeHelpersKt.f135651a);
                if (expressionM123356N == null) {
                    expressionM123356N = Image.f143181l;
                }
                Expression expression = expressionM123356N;
                Expression expressionM123384v = JsonParser.m123384v(json, "start", ParsingConvertersKt.m123466d(), Image.f143185p, logger, env, TypeHelpersKt.f135652b);
                Intrinsics.m151743i(expressionM123384v, "readExpression(json, \"st…er, env, TYPE_HELPER_INT)");
                Expression expressionM123355M = JsonParser.m123355M(json, "tint_color", ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f);
                Expression expressionM123356N2 = JsonParser.m123356N(json, "tint_mode", DivBlendMode.INSTANCE.m124964a(), logger, env, Image.f143182m, Image.f143184o);
                if (expressionM123356N2 == null) {
                    expressionM123356N2 = Image.f143182m;
                }
                Expression expression2 = expressionM123356N2;
                Expression expressionM123385w = JsonParser.m123385w(json, "url", ParsingConvertersKt.m123468f(), logger, env, TypeHelpersKt.f135655e);
                Intrinsics.m151743i(expressionM123385w, "readExpression(json, \"ur…er, env, TYPE_HELPER_URI)");
                DivFixedSize divFixedSize3 = (DivFixedSize) JsonParser.m123345C(json, "width", companion.m125855b(), logger, env);
                if (divFixedSize3 == null) {
                    divFixedSize3 = Image.f143183n;
                }
                DivFixedSize divFixedSize4 = divFixedSize3;
                Intrinsics.m151743i(divFixedSize4, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
                return new Image(accessibility, divFixedSize2, expression, expressionM123384v, expressionM123355M, expression2, expressionM123385w, divFixedSize4);
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m128954b() {
                return Image.f143186q;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            Expression.Companion companion = Expression.INSTANCE;
            int i3 = 1;
            f143180k = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(20L), i3, null == true ? 1 : 0);
            f143181l = companion.m124188a(Boolean.FALSE);
            f143182m = companion.m124188a(DivBlendMode.SOURCE_IN);
            f143183n = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(20L), i3, null == true ? 1 : 0);
            f143184o = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivBlendMode.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Image$Companion$TYPE_HELPER_TINT_MODE$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivBlendMode);
                }
            });
            f143185p = new ValueValidator() { // from class: com.yandex.div2.cg
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivText.Image.m128933b(((Long) obj).longValue());
                }
            };
            f143186q = new Function2<ParsingEnvironment, JSONObject, Image>() { // from class: com.yandex.div2.DivText$Image$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivText.Image invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return DivText.Image.INSTANCE.m128953a(env, it);
                }
            };
        }

        public Image(Accessibility accessibility, DivFixedSize height, Expression preloadRequired, Expression start, Expression expression, Expression tintMode, Expression url, DivFixedSize width) {
            Intrinsics.m151744j(height, "height");
            Intrinsics.m151744j(preloadRequired, "preloadRequired");
            Intrinsics.m151744j(start, "start");
            Intrinsics.m151744j(tintMode, "tintMode");
            Intrinsics.m151744j(url, "url");
            Intrinsics.m151744j(width, "width");
            this.accessibility = accessibility;
            this.height = height;
            this.preloadRequired = preloadRequired;
            this.start = start;
            this.tintColor = expression;
            this.tintMode = tintMode;
            this.url = url;
            this.width = width;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final boolean m128933b(long j3) {
            return j3 >= 0;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode();
            Accessibility accessibility = this.accessibility;
            int iMo122799c = iHashCode + (accessibility != null ? accessibility.mo122799c() : 0) + this.height.mo122799c() + this.preloadRequired.hashCode() + this.start.hashCode();
            Expression expression = this.tintColor;
            int iHashCode2 = iMo122799c + (expression != null ? expression.hashCode() : 0) + this.tintMode.hashCode() + this.url.hashCode() + this.width.mo122799c();
            this._hash = Integer.valueOf(iHashCode2);
            return iHashCode2;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            Accessibility accessibility = this.accessibility;
            if (accessibility != null) {
                jSONObject.put("accessibility", accessibility.mo124139u());
            }
            DivFixedSize divFixedSize = this.height;
            if (divFixedSize != null) {
                jSONObject.put("height", divFixedSize.mo124139u());
            }
            JsonParserKt.m123402i(jSONObject, "preload_required", this.preloadRequired);
            JsonParserKt.m123402i(jSONObject, "start", this.start);
            JsonParserKt.m123403j(jSONObject, "tint_color", this.tintColor, ParsingConvertersKt.m123464b());
            JsonParserKt.m123403j(jSONObject, "tint_mode", this.tintMode, new Function1<DivBlendMode, String>() { // from class: com.yandex.div2.DivText$Image$writeToJSON$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivBlendMode v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivBlendMode.INSTANCE.m124965b(v2);
                }
            });
            JsonParserKt.m123403j(jSONObject, "url", this.url, ParsingConvertersKt.m123469g());
            DivFixedSize divFixedSize2 = this.width;
            if (divFixedSize2 != null) {
                jSONObject.put("width", divFixedSize2.mo124139u());
            }
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0016\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001CB±\u0002\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\n¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001cH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010-R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u001c\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010/R\u001c\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010/R\u001c\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010/R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010/R\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010/R\u001c\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010/R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010/R\u001c\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010/R\u0018\u0010A\u001a\u0004\u0018\u00010\u001c8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, m150671d2 = {"Lcom/yandex/div2/DivText$Range;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "", "Lcom/yandex/div2/DivAction;", "actions", "Lcom/yandex/div2/DivTextRangeBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivTextRangeBorder;", "border", "Lcom/yandex/div/json/expressions/Expression;", "", TtmlNode.END, "", TtmlNode.ATTR_TTS_FONT_FAMILY, "fontFeatureSettings", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "fontWeightValue", "", "letterSpacing", "lineHeight", "start", "Lcom/yandex/div2/DivLineStyle;", "strike", "", "textColor", "Lcom/yandex/div2/DivShadow;", "textShadow", "topOffset", TtmlNode.UNDERLINE, "<init>", "(Ljava/util/List;Lcom/yandex/div2/DivTextRangeBackground;Lcom/yandex/div2/DivTextRangeBorder;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivShadow;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivTextRangeBackground;", "Lcom/yandex/div2/DivTextRangeBorder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/json/expressions/Expression;", "e", "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, "Lcom/yandex/div2/DivShadow;", CampaignEx.JSON_KEY_AD_Q, "r", "s", "Ljava/lang/Integer;", "_hash", "t", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class Range implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: A */
        private static final ValueValidator f143217A;

        /* JADX INFO: renamed from: B */
        private static final ValueValidator f143218B;

        /* JADX INFO: renamed from: C */
        private static final ValueValidator f143219C;

        /* JADX INFO: renamed from: D */
        private static final ValueValidator f143220D;

        /* JADX INFO: renamed from: E */
        private static final ValueValidator f143221E;

        /* JADX INFO: renamed from: F */
        private static final Function2 f143222F;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: u */
        private static final Expression f143224u = Expression.INSTANCE.m124188a(DivSizeUnit.SP);

        /* JADX INFO: renamed from: v */
        private static final TypeHelper f143225v;

        /* JADX INFO: renamed from: w */
        private static final TypeHelper f143226w;

        /* JADX INFO: renamed from: x */
        private static final TypeHelper f143227x;

        /* JADX INFO: renamed from: y */
        private static final TypeHelper f143228y;

        /* JADX INFO: renamed from: z */
        private static final ValueValidator f143229z;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List actions;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final DivTextRangeBackground background;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final DivTextRangeBorder border;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Expression end;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Expression fontFamily;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Expression fontFeatureSettings;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Expression fontSize;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Expression fontSizeUnit;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Expression fontWeight;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Expression fontWeightValue;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Expression letterSpacing;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final Expression lineHeight;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Expression start;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final Expression strike;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Expression textColor;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final DivShadow textShadow;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final Expression topOffset;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final Expression underline;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001f¨\u0006%"}, m150671d2 = {"Lcom/yandex/div2/DivText$Range$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivText$Range;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText$Range;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "END_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivSizeUnit;", "FONT_SIZE_UNIT_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "FONT_SIZE_VALIDATOR", "FONT_WEIGHT_VALUE_VALIDATOR", "LINE_HEIGHT_VALIDATOR", "START_VALIDATOR", "TOP_OFFSET_VALIDATOR", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_FONT_SIZE_UNIT", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivFontWeight;", "TYPE_HELPER_FONT_WEIGHT", "Lcom/yandex/div2/DivLineStyle;", "TYPE_HELPER_STRIKE", "TYPE_HELPER_UNDERLINE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Range m128982a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                List listM123362T = JsonParser.m123362T(json, "actions", DivAction.INSTANCE.m124647b(), logger, env);
                DivTextRangeBackground divTextRangeBackground = (DivTextRangeBackground) JsonParser.m123345C(json, C23480G2.f163257g, DivTextRangeBackground.INSTANCE.m129022b(), logger, env);
                DivTextRangeBorder divTextRangeBorder = (DivTextRangeBorder) JsonParser.m123345C(json, "border", DivTextRangeBorder.INSTANCE.m129039b(), logger, env);
                Function1 function1M123466d = ParsingConvertersKt.m123466d();
                ValueValidator valueValidator = Range.f143229z;
                TypeHelper typeHelper = TypeHelpersKt.f135652b;
                Expression expressionM123384v = JsonParser.m123384v(json, TtmlNode.END, function1M123466d, valueValidator, logger, env, typeHelper);
                Intrinsics.m151743i(expressionM123384v, "readExpression(json, \"en…er, env, TYPE_HELPER_INT)");
                TypeHelper typeHelper2 = TypeHelpersKt.f135653c;
                Expression expressionM123352J = JsonParser.m123352J(json, "font_family", logger, env, typeHelper2);
                Expression expressionM123352J2 = JsonParser.m123352J(json, "font_feature_settings", logger, env, typeHelper2);
                Expression expressionM123353K = JsonParser.m123353K(json, "font_size", ParsingConvertersKt.m123466d(), Range.f143217A, logger, env, typeHelper);
                Expression expressionM123356N = JsonParser.m123356N(json, "font_size_unit", DivSizeUnit.INSTANCE.m128119a(), logger, env, Range.f143224u, Range.f143225v);
                if (expressionM123356N == null) {
                    expressionM123356N = Range.f143224u;
                }
                Expression expression = expressionM123356N;
                Expression expressionM123355M = JsonParser.m123355M(json, "font_weight", DivFontWeight.INSTANCE.m125904a(), logger, env, Range.f143226w);
                Expression expressionM123353K2 = JsonParser.m123353K(json, "font_weight_value", ParsingConvertersKt.m123466d(), Range.f143218B, logger, env, typeHelper);
                Expression expressionM123355M2 = JsonParser.m123355M(json, "letter_spacing", ParsingConvertersKt.m123465c(), logger, env, TypeHelpersKt.f135654d);
                Expression expressionM123353K3 = JsonParser.m123353K(json, "line_height", ParsingConvertersKt.m123466d(), Range.f143219C, logger, env, typeHelper);
                Expression expressionM123384v2 = JsonParser.m123384v(json, "start", ParsingConvertersKt.m123466d(), Range.f143220D, logger, env, typeHelper);
                Intrinsics.m151743i(expressionM123384v2, "readExpression(json, \"st…er, env, TYPE_HELPER_INT)");
                DivLineStyle.Companion companion = DivLineStyle.INSTANCE;
                return new Range(listM123362T, divTextRangeBackground, divTextRangeBorder, expressionM123384v, expressionM123352J, expressionM123352J2, expressionM123353K, expression, expressionM123355M, expressionM123353K2, expressionM123355M2, expressionM123353K3, expressionM123384v2, JsonParser.m123355M(json, "strike", companion.m127079a(), logger, env, Range.f143227x), JsonParser.m123355M(json, "text_color", ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f), (DivShadow) JsonParser.m123345C(json, "text_shadow", DivShadow.INSTANCE.m128050b(), logger, env), JsonParser.m123353K(json, "top_offset", ParsingConvertersKt.m123466d(), Range.f143221E, logger, env, typeHelper), JsonParser.m123355M(json, TtmlNode.UNDERLINE, companion.m127079a(), logger, env, Range.f143228y));
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m128983b() {
                return Range.f143222F;
            }
        }

        static {
            TypeHelper.Companion companion = TypeHelper.INSTANCE;
            f143225v = companion.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Range$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivSizeUnit);
                }
            });
            f143226w = companion.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Range$Companion$TYPE_HELPER_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f143227x = companion.m123481a(ArraysKt.m150994p0(DivLineStyle.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Range$Companion$TYPE_HELPER_STRIKE$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivLineStyle);
                }
            });
            f143228y = companion.m123481a(ArraysKt.m150994p0(DivLineStyle.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Range$Companion$TYPE_HELPER_UNDERLINE$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivLineStyle);
                }
            });
            f143229z = new ValueValidator() { // from class: com.yandex.div2.dg
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivText.Range.m128964h(((Long) obj).longValue());
                }
            };
            f143217A = new ValueValidator() { // from class: com.yandex.div2.eg
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivText.Range.m128965i(((Long) obj).longValue());
                }
            };
            f143218B = new ValueValidator() { // from class: com.yandex.div2.fg
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivText.Range.m128966j(((Long) obj).longValue());
                }
            };
            f143219C = new ValueValidator() { // from class: com.yandex.div2.gg
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivText.Range.m128967k(((Long) obj).longValue());
                }
            };
            f143220D = new ValueValidator() { // from class: com.yandex.div2.hg
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivText.Range.m128968l(((Long) obj).longValue());
                }
            };
            f143221E = new ValueValidator() { // from class: com.yandex.div2.ig
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivText.Range.m128969m(((Long) obj).longValue());
                }
            };
            f143222F = new Function2<ParsingEnvironment, JSONObject, Range>() { // from class: com.yandex.div2.DivText$Range$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivText.Range invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return DivText.Range.INSTANCE.m128982a(env, it);
                }
            };
        }

        public Range(List list, DivTextRangeBackground divTextRangeBackground, DivTextRangeBorder divTextRangeBorder, Expression end, Expression expression, Expression expression2, Expression expression3, Expression fontSizeUnit, Expression expression4, Expression expression5, Expression expression6, Expression expression7, Expression start, Expression expression8, Expression expression9, DivShadow divShadow, Expression expression10, Expression expression11) {
            Intrinsics.m151744j(end, "end");
            Intrinsics.m151744j(fontSizeUnit, "fontSizeUnit");
            Intrinsics.m151744j(start, "start");
            this.actions = list;
            this.background = divTextRangeBackground;
            this.border = divTextRangeBorder;
            this.end = end;
            this.fontFamily = expression;
            this.fontFeatureSettings = expression2;
            this.fontSize = expression3;
            this.fontSizeUnit = fontSizeUnit;
            this.fontWeight = expression4;
            this.fontWeightValue = expression5;
            this.letterSpacing = expression6;
            this.lineHeight = expression7;
            this.start = start;
            this.strike = expression8;
            this.textColor = expression9;
            this.textShadow = divShadow;
            this.topOffset = expression10;
            this.underline = expression11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final boolean m128964h(long j3) {
            return j3 > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final boolean m128965i(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final boolean m128966j(long j3) {
            return j3 > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final boolean m128967k(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static final boolean m128968l(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final boolean m128969m(long j3) {
            return j3 >= 0;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            int iMo122799c;
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode();
            List list = this.actions;
            if (list != null) {
                Iterator it = list.iterator();
                iMo122799c = 0;
                while (it.hasNext()) {
                    iMo122799c += ((DivAction) it.next()).mo122799c();
                }
            } else {
                iMo122799c = 0;
            }
            int i3 = iHashCode + iMo122799c;
            DivTextRangeBackground divTextRangeBackground = this.background;
            int iMo122799c2 = i3 + (divTextRangeBackground != null ? divTextRangeBackground.mo122799c() : 0);
            DivTextRangeBorder divTextRangeBorder = this.border;
            int iMo122799c3 = iMo122799c2 + (divTextRangeBorder != null ? divTextRangeBorder.mo122799c() : 0) + this.end.hashCode();
            Expression expression = this.fontFamily;
            int iHashCode2 = iMo122799c3 + (expression != null ? expression.hashCode() : 0);
            Expression expression2 = this.fontFeatureSettings;
            int iHashCode3 = iHashCode2 + (expression2 != null ? expression2.hashCode() : 0);
            Expression expression3 = this.fontSize;
            int iHashCode4 = iHashCode3 + (expression3 != null ? expression3.hashCode() : 0) + this.fontSizeUnit.hashCode();
            Expression expression4 = this.fontWeight;
            int iHashCode5 = iHashCode4 + (expression4 != null ? expression4.hashCode() : 0);
            Expression expression5 = this.fontWeightValue;
            int iHashCode6 = iHashCode5 + (expression5 != null ? expression5.hashCode() : 0);
            Expression expression6 = this.letterSpacing;
            int iHashCode7 = iHashCode6 + (expression6 != null ? expression6.hashCode() : 0);
            Expression expression7 = this.lineHeight;
            int iHashCode8 = iHashCode7 + (expression7 != null ? expression7.hashCode() : 0) + this.start.hashCode();
            Expression expression8 = this.strike;
            int iHashCode9 = iHashCode8 + (expression8 != null ? expression8.hashCode() : 0);
            Expression expression9 = this.textColor;
            int iHashCode10 = iHashCode9 + (expression9 != null ? expression9.hashCode() : 0);
            DivShadow divShadow = this.textShadow;
            int iMo122799c4 = iHashCode10 + (divShadow != null ? divShadow.mo122799c() : 0);
            Expression expression10 = this.topOffset;
            int iHashCode11 = iMo122799c4 + (expression10 != null ? expression10.hashCode() : 0);
            Expression expression11 = this.underline;
            int iHashCode12 = iHashCode11 + (expression11 != null ? expression11.hashCode() : 0);
            this._hash = Integer.valueOf(iHashCode12);
            return iHashCode12;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonParserKt.m123399f(jSONObject, "actions", this.actions);
            DivTextRangeBackground divTextRangeBackground = this.background;
            if (divTextRangeBackground != null) {
                jSONObject.put(C23480G2.f163257g, divTextRangeBackground.mo124139u());
            }
            DivTextRangeBorder divTextRangeBorder = this.border;
            if (divTextRangeBorder != null) {
                jSONObject.put("border", divTextRangeBorder.mo124139u());
            }
            JsonParserKt.m123402i(jSONObject, TtmlNode.END, this.end);
            JsonParserKt.m123402i(jSONObject, "font_family", this.fontFamily);
            JsonParserKt.m123402i(jSONObject, "font_feature_settings", this.fontFeatureSettings);
            JsonParserKt.m123402i(jSONObject, "font_size", this.fontSize);
            JsonParserKt.m123403j(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivText$Range$writeToJSON$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivSizeUnit v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivSizeUnit.INSTANCE.m128120b(v2);
                }
            });
            JsonParserKt.m123403j(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivText$Range$writeToJSON$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonParserKt.m123402i(jSONObject, "font_weight_value", this.fontWeightValue);
            JsonParserKt.m123402i(jSONObject, "letter_spacing", this.letterSpacing);
            JsonParserKt.m123402i(jSONObject, "line_height", this.lineHeight);
            JsonParserKt.m123402i(jSONObject, "start", this.start);
            JsonParserKt.m123403j(jSONObject, "strike", this.strike, new Function1<DivLineStyle, String>() { // from class: com.yandex.div2.DivText$Range$writeToJSON$3
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivLineStyle v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivLineStyle.INSTANCE.m127080b(v2);
                }
            });
            JsonParserKt.m123403j(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
            DivShadow divShadow = this.textShadow;
            if (divShadow != null) {
                jSONObject.put("text_shadow", divShadow.mo124139u());
            }
            JsonParserKt.m123402i(jSONObject, "top_offset", this.topOffset);
            JsonParserKt.m123403j(jSONObject, TtmlNode.UNDERLINE, this.underline, new Function1<DivLineStyle, String>() { // from class: com.yandex.div2.DivText$Range$writeToJSON$4
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivLineStyle v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivLineStyle.INSTANCE.m127080b(v2);
                }
            });
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        Expression expressionM124188a = companion.m124188a(100L);
        Expression expressionM124188a2 = companion.m124188a(Double.valueOf(0.6d));
        Expression expressionM124188a3 = companion.m124188a(DivAnimation.Name.FADE);
        Double dValueOf = Double.valueOf(1.0d);
        f143084j0 = new DivAnimation(expressionM124188a, expressionM124188a2, null, null, expressionM124188a3, null, null, companion.m124188a(dValueOf), 108, null);
        f143085k0 = companion.m124188a(dValueOf);
        f143086l0 = companion.m124188a(12L);
        f143087m0 = companion.m124188a(DivSizeUnit.SP);
        f143088n0 = companion.m124188a(DivFontWeight.REGULAR);
        f143089o0 = new DivSize.WrapContent(new DivWrapContentSize(null, null, null == true ? 1 : 0, 7, null));
        f143090p0 = companion.m124188a(Double.valueOf(0.0d));
        f143091q0 = companion.m124188a(Boolean.FALSE);
        DivLineStyle divLineStyle = DivLineStyle.NONE;
        f143092r0 = companion.m124188a(divLineStyle);
        f143093s0 = companion.m124188a(DivAlignmentHorizontal.START);
        f143094t0 = companion.m124188a(DivAlignmentVertical.TOP);
        f143095u0 = companion.m124188a(-16777216);
        f143096v0 = companion.m124188a(divLineStyle);
        f143097w0 = companion.m124188a(DivVisibility.VISIBLE);
        f143098x0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f143099y0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f143100z0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f143066A0 = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivSizeUnit);
            }
        });
        f143067B0 = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_FONT_WEIGHT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivFontWeight);
            }
        });
        f143068C0 = companion2.m123481a(ArraysKt.m150994p0(DivLineStyle.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_STRIKE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivLineStyle);
            }
        });
        f143069D0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_TEXT_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f143070E0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_TEXT_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f143071F0 = companion2.m123481a(ArraysKt.m150994p0(DivLineStyle.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_UNDERLINE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivLineStyle);
            }
        });
        f143072G0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivText$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f143073H0 = new ValueValidator() { // from class: com.yandex.div2.tf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivText.m128872K(((Double) obj).doubleValue());
            }
        };
        f143074I0 = new ValueValidator() { // from class: com.yandex.div2.uf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivText.m128873L(((Long) obj).longValue());
            }
        };
        f143075J0 = new ValueValidator() { // from class: com.yandex.div2.vf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivText.m128874M(((Long) obj).longValue());
            }
        };
        f143076K0 = new ValueValidator() { // from class: com.yandex.div2.wf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivText.m128875N(((Long) obj).longValue());
            }
        };
        f143077L0 = new ValueValidator() { // from class: com.yandex.div2.xf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivText.m128876O(((Long) obj).longValue());
            }
        };
        f143078M0 = new ValueValidator() { // from class: com.yandex.div2.yf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivText.m128877P(((Long) obj).longValue());
            }
        };
        f143079N0 = new ValueValidator() { // from class: com.yandex.div2.zf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivText.m128878Q(((Long) obj).longValue());
            }
        };
        f143080O0 = new ValueValidator() { // from class: com.yandex.div2.ag
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivText.m128879R(((Long) obj).longValue());
            }
        };
        f143081P0 = new ListValidator() { // from class: com.yandex.div2.bg
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivText.m128880S(list);
            }
        };
        f143082Q0 = new Function2<ParsingEnvironment, JSONObject, DivText>() { // from class: com.yandex.div2.DivText$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivText invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivText.INSTANCE.m128917a(env, it);
            }
        };
    }

    public DivText(DivAccessibility divAccessibility, DivAction divAction, DivAnimation actionAnimation, List list, Expression expression, Expression expression2, Expression alpha, Expression expression3, List list2, DivBorder divBorder, Expression expression4, List list3, List list4, Ellipsis ellipsis, List list5, DivFocus divFocus, Expression expression5, Expression expression6, Expression expression7, Expression fontSize, Expression fontSizeUnit, Expression fontWeight, Expression expression8, DivSize height, String str, List list6, DivLayoutProvider divLayoutProvider, Expression letterSpacing, Expression expression9, List list7, DivEdgeInsets divEdgeInsets, Expression expression10, Expression expression11, DivEdgeInsets divEdgeInsets2, List list8, Expression expression12, Expression expression13, Expression selectable, List list9, Expression strike, Expression text, Expression textAlignmentHorizontal, Expression textAlignmentVertical, Expression textColor, DivTextGradient divTextGradient, DivShadow divShadow, List list10, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list11, Expression underline, List list12, List list13, Expression visibility, DivVisibilityAction divVisibilityAction, List list14, DivSize width) {
        Intrinsics.m151744j(actionAnimation, "actionAnimation");
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(fontSize, "fontSize");
        Intrinsics.m151744j(fontSizeUnit, "fontSizeUnit");
        Intrinsics.m151744j(fontWeight, "fontWeight");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(letterSpacing, "letterSpacing");
        Intrinsics.m151744j(selectable, "selectable");
        Intrinsics.m151744j(strike, "strike");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(textAlignmentHorizontal, "textAlignmentHorizontal");
        Intrinsics.m151744j(textAlignmentVertical, "textAlignmentVertical");
        Intrinsics.m151744j(textColor, "textColor");
        Intrinsics.m151744j(underline, "underline");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        this.accessibility = divAccessibility;
        this.action = divAction;
        this.actionAnimation = actionAnimation;
        this.actions = list;
        this.alignmentHorizontal = expression;
        this.alignmentVertical = expression2;
        this.alpha = alpha;
        this.autoEllipsize = expression3;
        this.background = list2;
        this.border = divBorder;
        this.columnSpan = expression4;
        this.disappearActions = list3;
        this.doubletapActions = list4;
        this.ellipsis = ellipsis;
        this.extensions = list5;
        this.focus = divFocus;
        this.focusedTextColor = expression5;
        this.fontFamily = expression6;
        this.fontFeatureSettings = expression7;
        this.fontSize = fontSize;
        this.fontSizeUnit = fontSizeUnit;
        this.fontWeight = fontWeight;
        this.fontWeightValue = expression8;
        this.height = height;
        this.id = str;
        this.images = list6;
        this.layoutProvider = divLayoutProvider;
        this.letterSpacing = letterSpacing;
        this.lineHeight = expression9;
        this.longtapActions = list7;
        this.margins = divEdgeInsets;
        this.maxLines = expression10;
        this.minHiddenLines = expression11;
        this.paddings = divEdgeInsets2;
        this.ranges = list8;
        this.reuseId = expression12;
        this.rowSpan = expression13;
        this.selectable = selectable;
        this.selectedActions = list9;
        this.strike = strike;
        this.text = text;
        this.textAlignmentHorizontal = textAlignmentHorizontal;
        this.textAlignmentVertical = textAlignmentVertical;
        this.textColor = textColor;
        this.textGradient = divTextGradient;
        this.textShadow = divShadow;
        this.tooltips = list10;
        this.transform = divTransform;
        this.transitionChange = divChangeTransition;
        this.transitionIn = divAppearanceTransition;
        this.transitionOut = divAppearanceTransition2;
        this.transitionTriggers = list11;
        this.underline = underline;
        this.variableTriggers = list12;
        this.variables = list13;
        this.visibility = visibility;
        this.visibilityAction = divVisibilityAction;
        this.visibilityActions = list14;
        this.width = width;
    }

    /* JADX INFO: renamed from: B0 */
    public static /* synthetic */ DivText m128863B0(DivText divText, DivAccessibility divAccessibility, DivAction divAction, DivAnimation divAnimation, List list, Expression expression, Expression expression2, Expression expression3, Expression expression4, List list2, DivBorder divBorder, Expression expression5, List list3, List list4, Ellipsis ellipsis, List list5, DivFocus divFocus, Expression expression6, Expression expression7, Expression expression8, Expression expression9, Expression expression10, Expression expression11, Expression expression12, DivSize divSize, String str, List list6, DivLayoutProvider divLayoutProvider, Expression expression13, Expression expression14, List list7, DivEdgeInsets divEdgeInsets, Expression expression15, Expression expression16, DivEdgeInsets divEdgeInsets2, List list8, Expression expression17, Expression expression18, Expression expression19, List list9, Expression expression20, Expression expression21, Expression expression22, Expression expression23, Expression expression24, DivTextGradient divTextGradient, DivShadow divShadow, List list10, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list11, Expression expression25, List list12, List list13, Expression expression26, DivVisibilityAction divVisibilityAction, List list14, DivSize divSize2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        DivAccessibility accessibility = (i3 & 1) != 0 ? divText.getAccessibility() : divAccessibility;
        DivAction divAction2 = (i3 & 2) != 0 ? divText.action : divAction;
        DivAnimation divAnimation2 = (i3 & 4) != 0 ? divText.actionAnimation : divAnimation;
        List list15 = (i3 & 8) != 0 ? divText.actions : list;
        Expression alignmentHorizontal = (i3 & 16) != 0 ? divText.getAlignmentHorizontal() : expression;
        Expression alignmentVertical = (i3 & 32) != 0 ? divText.getAlignmentVertical() : expression2;
        Expression alpha = (i3 & 64) != 0 ? divText.getAlpha() : expression3;
        Expression expression27 = (i3 & 128) != 0 ? divText.autoEllipsize : expression4;
        List background = (i3 & 256) != 0 ? divText.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : list2;
        DivBorder border = (i3 & 512) != 0 ? divText.getBorder() : divBorder;
        Expression columnSpan = (i3 & 1024) != 0 ? divText.getColumnSpan() : expression5;
        List disappearActions = (i3 & C13781a.f101803n) != 0 ? divText.getDisappearActions() : list3;
        List list16 = (i3 & 4096) != 0 ? divText.doubletapActions : list4;
        Ellipsis ellipsis2 = (i3 & Segment.SIZE) != 0 ? divText.ellipsis : ellipsis;
        List extensions = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divText.getExtensions() : list5;
        DivFocus focus = (i3 & 32768) != 0 ? divText.getFocus() : divFocus;
        List list17 = extensions;
        Expression expression28 = (i3 & 65536) != 0 ? divText.focusedTextColor : expression6;
        Expression expression29 = (i3 & 131072) != 0 ? divText.fontFamily : expression7;
        Expression expression30 = (i3 & 262144) != 0 ? divText.fontFeatureSettings : expression8;
        Expression expression31 = (i3 & 524288) != 0 ? divText.fontSize : expression9;
        Expression expression32 = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divText.fontSizeUnit : expression10;
        Expression expression33 = (i3 & 2097152) != 0 ? divText.fontWeight : expression11;
        Expression expression34 = (i3 & 4194304) != 0 ? divText.fontWeightValue : expression12;
        DivSize height = (i3 & 8388608) != 0 ? divText.getHeight() : divSize;
        String id = (i3 & 16777216) != 0 ? divText.getId() : str;
        Expression expression35 = expression34;
        List list18 = (i3 & 33554432) != 0 ? divText.images : list6;
        DivLayoutProvider layoutProvider = (i3 & 67108864) != 0 ? divText.getLayoutProvider() : divLayoutProvider;
        List list19 = list18;
        Expression expression36 = (i3 & 134217728) != 0 ? divText.letterSpacing : expression13;
        Expression expression37 = (i3 & DriveFile.MODE_READ_ONLY) != 0 ? divText.lineHeight : expression14;
        List list20 = (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? divText.longtapActions : list7;
        DivEdgeInsets margins = (i3 & 1073741824) != 0 ? divText.getMargins() : divEdgeInsets;
        Expression expression38 = (i3 & Integer.MIN_VALUE) != 0 ? divText.maxLines : expression15;
        Expression expression39 = (i4 & 1) != 0 ? divText.minHiddenLines : expression16;
        DivEdgeInsets paddings = (i4 & 2) != 0 ? divText.getPaddings() : divEdgeInsets2;
        Expression expression40 = expression39;
        List list21 = (i4 & 4) != 0 ? divText.ranges : list8;
        Expression reuseId = (i4 & 8) != 0 ? divText.getReuseId() : expression17;
        Expression rowSpan = (i4 & 16) != 0 ? divText.getRowSpan() : expression18;
        List list22 = list21;
        Expression expression41 = (i4 & 32) != 0 ? divText.selectable : expression19;
        return divText.m128914A0(accessibility, divAction2, divAnimation2, list15, alignmentHorizontal, alignmentVertical, alpha, expression27, background, border, columnSpan, disappearActions, list16, ellipsis2, list17, focus, expression28, expression29, expression30, expression31, expression32, expression33, expression35, height, id, list19, layoutProvider, expression36, expression37, list20, margins, expression38, expression40, paddings, list22, reuseId, rowSpan, expression41, (i4 & 64) != 0 ? divText.getSelectedActions() : list9, (i4 & 128) != 0 ? divText.strike : expression20, (i4 & 256) != 0 ? divText.text : expression21, (i4 & 512) != 0 ? divText.textAlignmentHorizontal : expression22, (i4 & 1024) != 0 ? divText.textAlignmentVertical : expression23, (i4 & C13781a.f101803n) != 0 ? divText.textColor : expression24, (i4 & 4096) != 0 ? divText.textGradient : divTextGradient, (i4 & Segment.SIZE) != 0 ? divText.textShadow : divShadow, (i4 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divText.getTooltips() : list10, (i4 & 32768) != 0 ? divText.getTransform() : divTransform, (i4 & 65536) != 0 ? divText.getTransitionChange() : divChangeTransition, (i4 & 131072) != 0 ? divText.getTransitionIn() : divAppearanceTransition, (i4 & 262144) != 0 ? divText.getTransitionOut() : divAppearanceTransition2, (i4 & 524288) != 0 ? divText.getTransitionTriggers() : list11, (i4 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divText.underline : expression25, (i4 & 2097152) != 0 ? divText.getVariableTriggers() : list12, (i4 & 4194304) != 0 ? divText.getVariables() : list13, (i4 & 8388608) != 0 ? divText.getVisibility() : expression26, (i4 & 16777216) != 0 ? divText.getVisibilityAction() : divVisibilityAction, (i4 & 33554432) != 0 ? divText.getVisibilityActions() : list14, (i4 & 67108864) != 0 ? divText.getWidth() : divSize2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final boolean m128872K(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final boolean m128873L(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final boolean m128874M(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final boolean m128875N(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final boolean m128876O(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final boolean m128877P(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final boolean m128878Q(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final boolean m128879R(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final boolean m128880S(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: A, reason: from getter */
    public DivBorder getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: A0 */
    public DivText m128914A0(DivAccessibility accessibility, DivAction action, DivAnimation actionAnimation, List actions, Expression alignmentHorizontal, Expression alignmentVertical, Expression alpha, Expression autoEllipsize, List background, DivBorder border, Expression columnSpan, List disappearActions, List doubletapActions, Ellipsis ellipsis, List extensions, DivFocus focus, Expression focusedTextColor, Expression fontFamily, Expression fontFeatureSettings, Expression fontSize, Expression fontSizeUnit, Expression fontWeight, Expression fontWeightValue, DivSize height, String id, List images, DivLayoutProvider layoutProvider, Expression letterSpacing, Expression lineHeight, List longtapActions, DivEdgeInsets margins, Expression maxLines, Expression minHiddenLines, DivEdgeInsets paddings, List ranges, Expression reuseId, Expression rowSpan, Expression selectable, List selectedActions, Expression strike, Expression text, Expression textAlignmentHorizontal, Expression textAlignmentVertical, Expression textColor, DivTextGradient textGradient, DivShadow textShadow, List tooltips, DivTransform transform, DivChangeTransition transitionChange, DivAppearanceTransition transitionIn, DivAppearanceTransition transitionOut, List transitionTriggers, Expression underline, List variableTriggers, List variables, Expression visibility, DivVisibilityAction visibilityAction, List visibilityActions, DivSize width) {
        Intrinsics.m151744j(actionAnimation, "actionAnimation");
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(fontSize, "fontSize");
        Intrinsics.m151744j(fontSizeUnit, "fontSizeUnit");
        Intrinsics.m151744j(fontWeight, "fontWeight");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(letterSpacing, "letterSpacing");
        Intrinsics.m151744j(selectable, "selectable");
        Intrinsics.m151744j(strike, "strike");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(textAlignmentHorizontal, "textAlignmentHorizontal");
        Intrinsics.m151744j(textAlignmentVertical, "textAlignmentVertical");
        Intrinsics.m151744j(textColor, "textColor");
        Intrinsics.m151744j(underline, "underline");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        return new DivText(accessibility, action, actionAnimation, actions, alignmentHorizontal, alignmentVertical, alpha, autoEllipsize, background, border, columnSpan, disappearActions, doubletapActions, ellipsis, extensions, focus, focusedTextColor, fontFamily, fontFeatureSettings, fontSize, fontSizeUnit, fontWeight, fontWeightValue, height, id, images, layoutProvider, letterSpacing, lineHeight, longtapActions, margins, maxLines, minHiddenLines, paddings, ranges, reuseId, rowSpan, selectable, selectedActions, strike, text, textAlignmentHorizontal, textAlignmentVertical, textColor, textGradient, textShadow, tooltips, transform, transitionChange, transitionIn, transitionOut, transitionTriggers, underline, variableTriggers, variables, visibility, visibilityAction, visibilityActions, width);
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public List getVariableTriggers() {
        return this.variableTriggers;
    }

    /* JADX INFO: renamed from: D0 */
    public /* synthetic */ int m128916D0() {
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
        DivAction divAction = this.action;
        int iMo122799c15 = iMo122799c14 + (divAction != null ? divAction.mo122799c() : 0) + this.actionAnimation.mo122799c();
        List list = this.actions;
        if (list != null) {
            Iterator it = list.iterator();
            iMo122799c = 0;
            while (it.hasNext()) {
                iMo122799c += ((DivAction) it.next()).mo122799c();
            }
        } else {
            iMo122799c = 0;
        }
        int i3 = iMo122799c15 + iMo122799c;
        Expression alignmentHorizontal = getAlignmentHorizontal();
        int iHashCode2 = i3 + (alignmentHorizontal != null ? alignmentHorizontal.hashCode() : 0);
        Expression alignmentVertical = getAlignmentVertical();
        int iHashCode3 = iHashCode2 + (alignmentVertical != null ? alignmentVertical.hashCode() : 0) + getAlpha().hashCode();
        Expression expression = this.autoEllipsize;
        int iHashCode4 = iHashCode3 + (expression != null ? expression.hashCode() : 0);
        List background = getIo.appmetrica.analytics.impl.G2.g java.lang.String();
        if (background != null) {
            Iterator it2 = background.iterator();
            iMo122799c2 = 0;
            while (it2.hasNext()) {
                iMo122799c2 += ((DivBackground) it2.next()).mo122799c();
            }
        } else {
            iMo122799c2 = 0;
        }
        int i4 = iHashCode4 + iMo122799c2;
        DivBorder border = getBorder();
        int iMo122799c16 = i4 + (border != null ? border.mo122799c() : 0);
        Expression columnSpan = getColumnSpan();
        int iHashCode5 = iMo122799c16 + (columnSpan != null ? columnSpan.hashCode() : 0);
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
        int i5 = iHashCode5 + iMo122799c3;
        List list2 = this.doubletapActions;
        if (list2 != null) {
            Iterator it4 = list2.iterator();
            iMo122799c4 = 0;
            while (it4.hasNext()) {
                iMo122799c4 += ((DivAction) it4.next()).mo122799c();
            }
        } else {
            iMo122799c4 = 0;
        }
        int i6 = i5 + iMo122799c4;
        Ellipsis ellipsis = this.ellipsis;
        int iMo122799c17 = i6 + (ellipsis != null ? ellipsis.mo122799c() : 0);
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
        int i7 = iMo122799c17 + iMo122799c5;
        DivFocus focus = getFocus();
        int iMo122799c18 = i7 + (focus != null ? focus.mo122799c() : 0);
        Expression expression2 = this.focusedTextColor;
        int iHashCode6 = iMo122799c18 + (expression2 != null ? expression2.hashCode() : 0);
        Expression expression3 = this.fontFamily;
        int iHashCode7 = iHashCode6 + (expression3 != null ? expression3.hashCode() : 0);
        Expression expression4 = this.fontFeatureSettings;
        int iHashCode8 = iHashCode7 + (expression4 != null ? expression4.hashCode() : 0) + this.fontSize.hashCode() + this.fontSizeUnit.hashCode() + this.fontWeight.hashCode();
        Expression expression5 = this.fontWeightValue;
        int iHashCode9 = iHashCode8 + (expression5 != null ? expression5.hashCode() : 0) + getHeight().mo122799c();
        String id = getId();
        int iHashCode10 = iHashCode9 + (id != null ? id.hashCode() : 0);
        List list3 = this.images;
        if (list3 != null) {
            Iterator it6 = list3.iterator();
            iMo122799c6 = 0;
            while (it6.hasNext()) {
                iMo122799c6 += ((Image) it6.next()).mo122799c();
            }
        } else {
            iMo122799c6 = 0;
        }
        int i8 = iHashCode10 + iMo122799c6;
        DivLayoutProvider layoutProvider = getLayoutProvider();
        int iMo122799c19 = i8 + (layoutProvider != null ? layoutProvider.mo122799c() : 0) + this.letterSpacing.hashCode();
        Expression expression6 = this.lineHeight;
        int iHashCode11 = iMo122799c19 + (expression6 != null ? expression6.hashCode() : 0);
        List list4 = this.longtapActions;
        if (list4 != null) {
            Iterator it7 = list4.iterator();
            iMo122799c7 = 0;
            while (it7.hasNext()) {
                iMo122799c7 += ((DivAction) it7.next()).mo122799c();
            }
        } else {
            iMo122799c7 = 0;
        }
        int i9 = iHashCode11 + iMo122799c7;
        DivEdgeInsets margins = getMargins();
        int iMo122799c20 = i9 + (margins != null ? margins.mo122799c() : 0);
        Expression expression7 = this.maxLines;
        int iHashCode12 = iMo122799c20 + (expression7 != null ? expression7.hashCode() : 0);
        Expression expression8 = this.minHiddenLines;
        int iHashCode13 = iHashCode12 + (expression8 != null ? expression8.hashCode() : 0);
        DivEdgeInsets paddings = getPaddings();
        int iMo122799c21 = iHashCode13 + (paddings != null ? paddings.mo122799c() : 0);
        List list5 = this.ranges;
        if (list5 != null) {
            Iterator it8 = list5.iterator();
            iMo122799c8 = 0;
            while (it8.hasNext()) {
                iMo122799c8 += ((Range) it8.next()).mo122799c();
            }
        } else {
            iMo122799c8 = 0;
        }
        int i10 = iMo122799c21 + iMo122799c8;
        Expression reuseId = getReuseId();
        int iHashCode14 = i10 + (reuseId != null ? reuseId.hashCode() : 0);
        Expression rowSpan = getRowSpan();
        int iHashCode15 = iHashCode14 + (rowSpan != null ? rowSpan.hashCode() : 0) + this.selectable.hashCode();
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
        int iHashCode16 = iHashCode15 + iMo122799c9 + this.strike.hashCode() + this.text.hashCode() + this.textAlignmentHorizontal.hashCode() + this.textAlignmentVertical.hashCode() + this.textColor.hashCode();
        DivTextGradient divTextGradient = this.textGradient;
        int iMo122799c22 = iHashCode16 + (divTextGradient != null ? divTextGradient.mo122799c() : 0);
        DivShadow divShadow = this.textShadow;
        int iMo122799c23 = iMo122799c22 + (divShadow != null ? divShadow.mo122799c() : 0);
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
        int i11 = iMo122799c23 + iMo122799c10;
        DivTransform transform = getTransform();
        int iMo122799c24 = i11 + (transform != null ? transform.mo122799c() : 0);
        DivChangeTransition transitionChange = getTransitionChange();
        int iMo122799c25 = iMo122799c24 + (transitionChange != null ? transitionChange.mo122799c() : 0);
        DivAppearanceTransition transitionIn = getTransitionIn();
        int iMo122799c26 = iMo122799c25 + (transitionIn != null ? transitionIn.mo122799c() : 0);
        DivAppearanceTransition transitionOut = getTransitionOut();
        int iMo122799c27 = iMo122799c26 + (transitionOut != null ? transitionOut.mo122799c() : 0);
        List transitionTriggers = getTransitionTriggers();
        int iHashCode17 = iMo122799c27 + (transitionTriggers != null ? transitionTriggers.hashCode() : 0) + this.underline.hashCode();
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
        int i12 = iHashCode17 + iMo122799c11;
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
        int iHashCode18 = i12 + iMo122799c12 + getVisibility().hashCode();
        DivVisibilityAction visibilityAction = getVisibilityAction();
        int iMo122799c28 = iHashCode18 + (visibilityAction != null ? visibilityAction.mo122799c() : 0);
        List visibilityActions = getVisibilityActions();
        if (visibilityActions != null) {
            Iterator it13 = visibilityActions.iterator();
            while (it13.hasNext()) {
                iMo122799c13 += ((DivVisibilityAction) it13.next()).mo122799c();
            }
        }
        int iMo122799c29 = iMo122799c28 + iMo122799c13 + getWidth().mo122799c();
        this._hash = Integer.valueOf(iMo122799c29);
        return iMo122799c29;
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
        DivAction divAction = this.action;
        if (divAction != null) {
            jSONObject.put("action", divAction.mo124139u());
        }
        DivAnimation divAnimation = this.actionAnimation;
        if (divAnimation != null) {
            jSONObject.put("action_animation", divAnimation.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "actions", this.actions);
        JsonParserKt.m123403j(jSONObject, "alignment_horizontal", getAlignmentHorizontal(), new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivText$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "alignment_vertical", getAlignmentVertical(), new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivText$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonParserKt.m123402i(jSONObject, "alpha", getAlpha());
        JsonParserKt.m123402i(jSONObject, "auto_ellipsize", this.autoEllipsize);
        JsonParserKt.m123399f(jSONObject, C23480G2.f163257g, getIo.appmetrica.analytics.impl.G2.g java.lang.String());
        DivBorder border = getBorder();
        if (border != null) {
            jSONObject.put("border", border.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "column_span", getColumnSpan());
        JsonParserKt.m123399f(jSONObject, "disappear_actions", getDisappearActions());
        JsonParserKt.m123399f(jSONObject, "doubletap_actions", this.doubletapActions);
        Ellipsis ellipsis = this.ellipsis;
        if (ellipsis != null) {
            jSONObject.put("ellipsis", ellipsis.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "extensions", getExtensions());
        DivFocus focus = getFocus();
        if (focus != null) {
            jSONObject.put("focus", focus.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, "focused_text_color", this.focusedTextColor, ParsingConvertersKt.m123464b());
        JsonParserKt.m123402i(jSONObject, "font_family", this.fontFamily);
        JsonParserKt.m123402i(jSONObject, "font_feature_settings", this.fontFeatureSettings);
        JsonParserKt.m123402i(jSONObject, "font_size", this.fontSize);
        JsonParserKt.m123403j(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivText$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivSizeUnit v2) {
                Intrinsics.m151744j(v2, "v");
                return DivSizeUnit.INSTANCE.m128120b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivText$writeToJSON$4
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
        JsonParserKt.m123401h(jSONObject, "id", getId(), null, 4, null);
        JsonParserKt.m123399f(jSONObject, "images", this.images);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        if (layoutProvider != null) {
            jSONObject.put("layout_provider", layoutProvider.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "letter_spacing", this.letterSpacing);
        JsonParserKt.m123402i(jSONObject, "line_height", this.lineHeight);
        JsonParserKt.m123399f(jSONObject, "longtap_actions", this.longtapActions);
        DivEdgeInsets margins = getMargins();
        if (margins != null) {
            jSONObject.put("margins", margins.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "max_lines", this.maxLines);
        JsonParserKt.m123402i(jSONObject, "min_hidden_lines", this.minHiddenLines);
        DivEdgeInsets paddings = getPaddings();
        if (paddings != null) {
            jSONObject.put("paddings", paddings.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "ranges", this.ranges);
        JsonParserKt.m123402i(jSONObject, "reuse_id", getReuseId());
        JsonParserKt.m123402i(jSONObject, "row_span", getRowSpan());
        JsonParserKt.m123402i(jSONObject, "selectable", this.selectable);
        JsonParserKt.m123399f(jSONObject, "selected_actions", getSelectedActions());
        JsonParserKt.m123403j(jSONObject, "strike", this.strike, new Function1<DivLineStyle, String>() { // from class: com.yandex.div2.DivText$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivLineStyle v2) {
                Intrinsics.m151744j(v2, "v");
                return DivLineStyle.INSTANCE.m127080b(v2);
            }
        });
        JsonParserKt.m123402i(jSONObject, "text", this.text);
        JsonParserKt.m123403j(jSONObject, "text_alignment_horizontal", this.textAlignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivText$writeToJSON$6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "text_alignment_vertical", this.textAlignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivText$writeToJSON$7
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
        DivTextGradient divTextGradient = this.textGradient;
        if (divTextGradient != null) {
            jSONObject.put("text_gradient", divTextGradient.mo124139u());
        }
        DivShadow divShadow = this.textShadow;
        if (divShadow != null) {
            jSONObject.put("text_shadow", divShadow.mo124139u());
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
        JsonParserKt.m123400g(jSONObject, "transition_triggers", getTransitionTriggers(), new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivText$writeToJSON$8
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "text", null, 4, null);
        JsonParserKt.m123403j(jSONObject, TtmlNode.UNDERLINE, this.underline, new Function1<DivLineStyle, String>() { // from class: com.yandex.div2.DivText$writeToJSON$9
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivLineStyle v2) {
                Intrinsics.m151744j(v2, "v");
                return DivLineStyle.INSTANCE.m127080b(v2);
            }
        });
        JsonParserKt.m123399f(jSONObject, "variable_triggers", getVariableTriggers());
        JsonParserKt.m123399f(jSONObject, "variables", getVariables());
        JsonParserKt.m123403j(jSONObject, "visibility", getVisibility(), new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivText$writeToJSON$10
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
