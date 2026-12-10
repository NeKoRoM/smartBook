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
@Metadata(m150670d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bU\b\u0016\u0018\u0000 ¦\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002§\u0001B\u0091\u0005\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\f\u0012\b\b\u0002\u0010'\u001a\u00020&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010-\u0012\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\f\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u0002020\f\u0012\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\f\u0012\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\f\u0012\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u0002070\f\u0012\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\n\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010@\u0012\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\n\u0012\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\n\u0012\u0010\b\u0002\u0010H\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010\n\u0012\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\f\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010K\u0012\u0010\b\u0002\u0010M\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\n\u0012\b\b\u0002\u0010N\u001a\u00020&¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u000200H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ\u0099\u0005\u0010V\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\n2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\f2\b\b\u0002\u0010'\u001a\u00020&2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010-2\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\f2\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u0002020\f2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\f2\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\f2\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f2\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u0002070\f2\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\n2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010@2\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\n2\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\n2\u0010\b\u0002\u0010H\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010\n2\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\f2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010K2\u0010\b\u0002\u0010M\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\n2\b\b\u0002\u0010N\u001a\u00020&H\u0016¢\u0006\u0004\bV\u0010WR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010^R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010b\u001a\u0004\bf\u0010dR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010b\u001a\u0004\bX\u0010dR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010`\u001a\u0004\b\\\u0010kR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010b\u001a\u0004\be\u0010dR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010bR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010`\u001a\u0004\bs\u0010kR\u001c\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010`R\"\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010`\u001a\u0004\bu\u0010kR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u0010bR\u001a\u0010'\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010y\u001a\u0004\bz\u0010{R\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u0010|\u001a\u0004\b}\u0010~R\u001e\u0010+\u001a\u0004\u0018\u00010*8\u0016X\u0096\u0004¢\u0006\u000e\n\u0004\bT\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010`R\u001f\u0010.\u001a\u0004\u0018\u00010-8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\bh\u0010\u0085\u0001R \u0010/\u001a\u0004\u0018\u00010-8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0084\u0001\u001a\u0006\b\u0082\u0001\u0010\u0085\u0001R\u001b\u00101\u001a\b\u0012\u0004\u0012\u0002000\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010bR\u001b\u00103\u001a\b\u0012\u0004\u0012\u0002020\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010bR\u001c\u00104\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010bR#\u00105\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0088\u0001\u0010b\u001a\u0004\bl\u0010dR#\u00106\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0089\u0001\u0010b\u001a\u0004\bj\u0010dR\u001b\u00108\u001a\b\u0012\u0004\u0012\u0002070\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010bR$\u00109\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010`\u001a\u0005\b\u0083\u0001\u0010kR#\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008c\u0001\u0010`\u001a\u0004\bp\u0010kR\u001f\u0010=\u001a\u0004\u0018\u00010<8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0005\b_\u0010\u008f\u0001R\u001f\u0010?\u001a\u0004\u0018\u00010>8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\br\u0010\u0092\u0001R \u0010A\u001a\u0004\u0018\u00010@8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0087\u0001\u0010\u0095\u0001R\u001f\u0010B\u001a\u0004\u0018\u00010@8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0094\u0001\u001a\u0005\bq\u0010\u0095\u0001R#\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0097\u0001\u0010`\u001a\u0004\bt\u0010kR$\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010`\u001a\u0005\b\u0099\u0001\u0010kR#\u0010H\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u009a\u0001\u0010`\u001a\u0004\bg\u0010kR\"\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\f8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010b\u001a\u0005\b\u009c\u0001\u0010dR \u0010L\u001a\u0004\u0018\u00010K8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u0086\u0001\u0010\u009f\u0001R#\u0010M\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b \u0001\u0010`\u001a\u0004\ba\u0010kR\u001c\u0010N\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b¡\u0001\u0010y\u001a\u0005\b¢\u0001\u0010{R\u001b\u0010¥\u0001\u001a\u0004\u0018\u0001008\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001¨\u0006¨\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivGifImage;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "Lcom/yandex/div2/DivAction;", "action", "Lcom/yandex/div2/DivAnimation;", "actionAnimation", "", "actions", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "alignmentVertical", "", "alpha", "Lcom/yandex/div2/DivAspect;", "aspect", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivBorder;", "border", "", "columnSpan", "contentAlignmentHorizontal", "contentAlignmentVertical", "Lcom/yandex/div2/DivDisappearAction;", "disappearActions", "doubletapActions", "Lcom/yandex/div2/DivExtension;", "extensions", "Lcom/yandex/div2/DivFocus;", "focus", "Landroid/net/Uri;", "gifUrl", "Lcom/yandex/div2/DivSize;", "height", "", "id", "Lcom/yandex/div2/DivLayoutProvider;", "layoutProvider", "longtapActions", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "paddings", "", "placeholderColor", "", "preloadRequired", "preview", "reuseId", "rowSpan", "Lcom/yandex/div2/DivImageScale;", "scale", "selectedActions", "Lcom/yandex/div2/DivTooltip;", "tooltips", "Lcom/yandex/div2/DivTransform;", "transform", "Lcom/yandex/div2/DivChangeTransition;", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransition;", "transitionIn", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", "Lcom/yandex/div2/DivTrigger;", "variableTriggers", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div2/DivVisibility;", "visibility", "Lcom/yandex/div2/DivVisibilityAction;", "visibilityAction", "visibilityActions", "width", "<init>", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div2/DivAction;Lcom/yandex/div2/DivAnimation;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAspect;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div2/DivLayoutProvider;Ljava/util/List;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "d0", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div2/DivAction;Lcom/yandex/div2/DivAnimation;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAspect;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div2/DivLayoutProvider;Ljava/util/List;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivGifImage;", "a", "Lcom/yandex/div2/DivAccessibility;", "t", "()Lcom/yandex/div2/DivAccessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivAction;", "Lcom/yandex/div2/DivAnimation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "e", "Lcom/yandex/div/json/expressions/Expression;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/json/expressions/Expression;", "f", "r", "g", "h", "Lcom/yandex/div2/DivAspect;", "i", "()Ljava/util/List;", "j", "Lcom/yandex/div2/DivBorder;", "A", "()Lcom/yandex/div2/DivBorder;", "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div2/DivFocus;", "s", "()Lcom/yandex/div2/DivFocus;", "Lcom/yandex/div2/DivSize;", "getHeight", "()Lcom/yandex/div2/DivSize;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/yandex/div2/DivLayoutProvider;", "x", "()Lcom/yandex/div2/DivLayoutProvider;", "v", "w", "Lcom/yandex/div2/DivEdgeInsets;", "()Lcom/yandex/div2/DivEdgeInsets;", "y", "z", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/yandex/div2/DivTransform;", "()Lcom/yandex/div2/DivTransform;", "H", "Lcom/yandex/div2/DivChangeTransition;", "()Lcom/yandex/div2/DivChangeTransition;", "I", "Lcom/yandex/div2/DivAppearanceTransition;", "()Lcom/yandex/div2/DivAppearanceTransition;", "J", "K", "L", "f0", "M", "N", "getVisibility", "O", "Lcom/yandex/div2/DivVisibilityAction;", "()Lcom/yandex/div2/DivVisibilityAction;", "P", "Q", "getWidth", "R", "Ljava/lang/Integer;", "_hash", "S", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivGifImage implements JSONSerializable, Hashable, DivBase {

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: T */
    private static final DivAnimation f138955T;

    /* JADX INFO: renamed from: U */
    private static final Expression f138956U;

    /* JADX INFO: renamed from: V */
    private static final Expression f138957V;

    /* JADX INFO: renamed from: W */
    private static final Expression f138958W;

    /* JADX INFO: renamed from: X */
    private static final DivSize.WrapContent f138959X;

    /* JADX INFO: renamed from: Y */
    private static final Expression f138960Y;

    /* JADX INFO: renamed from: Z */
    private static final Expression f138961Z;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f138962a0;

    /* JADX INFO: renamed from: b0 */
    private static final Expression f138963b0;

    /* JADX INFO: renamed from: c0 */
    private static final DivSize.MatchParent f138964c0;

    /* JADX INFO: renamed from: d0 */
    private static final TypeHelper f138965d0;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f138966e0;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f138967f0;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f138968g0;

    /* JADX INFO: renamed from: h0 */
    private static final TypeHelper f138969h0;

    /* JADX INFO: renamed from: i0 */
    private static final TypeHelper f138970i0;

    /* JADX INFO: renamed from: j0 */
    private static final ValueValidator f138971j0;

    /* JADX INFO: renamed from: k0 */
    private static final ValueValidator f138972k0;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f138973l0;

    /* JADX INFO: renamed from: m0 */
    private static final ListValidator f138974m0;

    /* JADX INFO: renamed from: n0 */
    private static final Function2 f138975n0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Expression preview;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Expression reuseId;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Expression rowSpan;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Expression scale;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final List selectedActions;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final List tooltips;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final DivTransform transform;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final DivChangeTransition transitionChange;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionIn;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionOut;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final List transitionTriggers;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final List variableTriggers;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final List variables;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final Expression visibility;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final DivVisibilityAction visibilityAction;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final List visibilityActions;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final DivSize width;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivAccessibility accessibility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DivAction action;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DivAnimation actionAnimation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List actions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Expression alignmentHorizontal;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Expression alignmentVertical;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Expression alpha;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final DivAspect aspect;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List background;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DivBorder border;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Expression columnSpan;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Expression contentAlignmentHorizontal;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Expression contentAlignmentVertical;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final List disappearActions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final List doubletapActions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final List extensions;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DivFocus focus;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Expression gifUrl;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final DivSize height;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final DivLayoutProvider layoutProvider;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final List longtapActions;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final DivEdgeInsets margins;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final DivEdgeInsets paddings;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Expression placeholderColor;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Expression preloadRequired;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0014R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0011R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00170,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00190,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020#0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002030,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0011R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, m150671d2 = {"Lcom/yandex/div2/DivGifImage$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivGifImage;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivGifImage;", "Lcom/yandex/div2/DivAnimation;", "ACTION_ANIMATION_DEFAULT_VALUE", "Lcom/yandex/div2/DivAnimation;", "Lcom/yandex/div/json/expressions/Expression;", "", "ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "COLUMN_SPAN_VALIDATOR", "Lcom/yandex/div2/DivAlignmentHorizontal;", "CONTENT_ALIGNMENT_HORIZONTAL_DEFAULT_VALUE", "Lcom/yandex/div2/DivAlignmentVertical;", "CONTENT_ALIGNMENT_VERTICAL_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "", "PLACEHOLDER_COLOR_DEFAULT_VALUE", "", "PRELOAD_REQUIRED_DEFAULT_VALUE", "ROW_SPAN_VALIDATOR", "Lcom/yandex/div2/DivImageScale;", "SCALE_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div2/DivTransitionTrigger;", "TRANSITION_TRIGGERS_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_ALIGNMENT_VERTICAL", "TYPE_HELPER_CONTENT_ALIGNMENT_HORIZONTAL", "TYPE_HELPER_CONTENT_ALIGNMENT_VERTICAL", "TYPE_HELPER_SCALE", "Lcom/yandex/div2/DivVisibility;", "TYPE_HELPER_VISIBILITY", "VISIBILITY_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "WIDTH_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivGifImage m126143a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivAccessibility divAccessibility = (DivAccessibility) JsonParser.m123345C(json, "accessibility", DivAccessibility.INSTANCE.m124609b(), logger, env);
            DivAction.Companion companion = DivAction.INSTANCE;
            DivAction divAction = (DivAction) JsonParser.m123345C(json, "action", companion.m124647b(), logger, env);
            DivAnimation divAnimation = (DivAnimation) JsonParser.m123345C(json, "action_animation", DivAnimation.INSTANCE.m124812b(), logger, env);
            if (divAnimation == null) {
                divAnimation = DivGifImage.f138955T;
            }
            DivAnimation divAnimation2 = divAnimation;
            Intrinsics.m151743i(divAnimation2, "JsonParser.readOptional(…N_ANIMATION_DEFAULT_VALUE");
            List listM123362T = JsonParser.m123362T(json, "actions", companion.m124647b(), logger, env);
            DivAlignmentHorizontal.Companion companion2 = DivAlignmentHorizontal.INSTANCE;
            Expression expressionM123355M = JsonParser.m123355M(json, "alignment_horizontal", companion2.m124788a(), logger, env, DivGifImage.f138965d0);
            DivAlignmentVertical.Companion companion3 = DivAlignmentVertical.INSTANCE;
            Expression expressionM123355M2 = JsonParser.m123355M(json, "alignment_vertical", companion3.m124794a(), logger, env, DivGifImage.f138966e0);
            Expression expressionM123354L = JsonParser.m123354L(json, "alpha", ParsingConvertersKt.m123465c(), DivGifImage.f138971j0, logger, env, DivGifImage.f138956U, TypeHelpersKt.f135654d);
            if (expressionM123354L == null) {
                expressionM123354L = DivGifImage.f138956U;
            }
            Expression expression = expressionM123354L;
            DivAspect divAspect = (DivAspect) JsonParser.m123345C(json, "aspect", DivAspect.INSTANCE.m124902b(), logger, env);
            List listM123362T2 = JsonParser.m123362T(json, C23480G2.f163257g, DivBackground.INSTANCE.m124916b(), logger, env);
            DivBorder divBorder = (DivBorder) JsonParser.m123345C(json, "border", DivBorder.INSTANCE.m124987b(), logger, env);
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivGifImage.f138972k0;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Expression expressionM123353K = JsonParser.m123353K(json, "column_span", function1M123466d, valueValidator, logger, env, typeHelper);
            Expression expressionM123356N = JsonParser.m123356N(json, "content_alignment_horizontal", companion2.m124788a(), logger, env, DivGifImage.f138957V, DivGifImage.f138967f0);
            if (expressionM123356N == null) {
                expressionM123356N = DivGifImage.f138957V;
            }
            Expression expression2 = expressionM123356N;
            Expression expressionM123356N2 = JsonParser.m123356N(json, "content_alignment_vertical", companion3.m124794a(), logger, env, DivGifImage.f138958W, DivGifImage.f138968g0);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivGifImage.f138958W;
            }
            Expression expression3 = expressionM123356N2;
            List listM123362T3 = JsonParser.m123362T(json, "disappear_actions", DivDisappearAction.INSTANCE.m125563b(), logger, env);
            List listM123362T4 = JsonParser.m123362T(json, "doubletap_actions", companion.m124647b(), logger, env);
            List listM123362T5 = JsonParser.m123362T(json, "extensions", DivExtension.INSTANCE.m125703b(), logger, env);
            DivFocus divFocus = (DivFocus) JsonParser.m123345C(json, "focus", DivFocus.INSTANCE.m125877b(), logger, env);
            Expression expressionM123385w = JsonParser.m123385w(json, CampaignEx.JSON_KEY_GIF_URL, ParsingConvertersKt.m123468f(), logger, env, TypeHelpersKt.f135655e);
            Intrinsics.m151743i(expressionM123385w, "readExpression(json, \"gi…er, env, TYPE_HELPER_URI)");
            DivSize.Companion companion4 = DivSize.INSTANCE;
            DivSize divSize = (DivSize) JsonParser.m123345C(json, "height", companion4.m128100b(), logger, env);
            if (divSize == null) {
                divSize = DivGifImage.f138959X;
            }
            DivSize divSize2 = divSize;
            Intrinsics.m151743i(divSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
            String str = (String) JsonParser.m123347E(json, "id", logger, env);
            DivLayoutProvider divLayoutProvider = (DivLayoutProvider) JsonParser.m123345C(json, "layout_provider", DivLayoutProvider.INSTANCE.m127068b(), logger, env);
            List listM123362T6 = JsonParser.m123362T(json, "longtap_actions", companion.m124647b(), logger, env);
            DivEdgeInsets.Companion companion5 = DivEdgeInsets.INSTANCE;
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", companion5.m125648b(), logger, env);
            DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", companion5.m125648b(), logger, env);
            Expression expressionM123356N3 = JsonParser.m123356N(json, "placeholder_color", ParsingConvertersKt.m123467e(), logger, env, DivGifImage.f138960Y, TypeHelpersKt.f135656f);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivGifImage.f138960Y;
            }
            Expression expression4 = expressionM123356N3;
            Expression expressionM123356N4 = JsonParser.m123356N(json, "preload_required", ParsingConvertersKt.m123463a(), logger, env, DivGifImage.f138961Z, TypeHelpersKt.f135651a);
            if (expressionM123356N4 == null) {
                expressionM123356N4 = DivGifImage.f138961Z;
            }
            Expression expression5 = expressionM123356N4;
            TypeHelper typeHelper2 = TypeHelpersKt.f135653c;
            Expression expressionM123352J = JsonParser.m123352J(json, "preview", logger, env, typeHelper2);
            Expression expressionM123352J2 = JsonParser.m123352J(json, "reuse_id", logger, env, typeHelper2);
            Expression expressionM123353K2 = JsonParser.m123353K(json, "row_span", ParsingConvertersKt.m123466d(), DivGifImage.f138973l0, logger, env, typeHelper);
            Expression expressionM123356N5 = JsonParser.m123356N(json, "scale", DivImageScale.INSTANCE.m126490a(), logger, env, DivGifImage.f138962a0, DivGifImage.f138969h0);
            if (expressionM123356N5 == null) {
                expressionM123356N5 = DivGifImage.f138962a0;
            }
            Expression expression6 = expressionM123356N5;
            List listM123362T7 = JsonParser.m123362T(json, "selected_actions", companion.m124647b(), logger, env);
            List listM123362T8 = JsonParser.m123362T(json, "tooltips", DivTooltip.INSTANCE.m129346b(), logger, env);
            DivTransform divTransform = (DivTransform) JsonParser.m123345C(json, "transform", DivTransform.INSTANCE.m129380b(), logger, env);
            DivChangeTransition divChangeTransition = (DivChangeTransition) JsonParser.m123345C(json, "transition_change", DivChangeTransition.INSTANCE.m125061b(), logger, env);
            DivAppearanceTransition.Companion companion6 = DivAppearanceTransition.INSTANCE;
            DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_in", companion6.m124879b(), logger, env);
            DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_out", companion6.m124879b(), logger, env);
            List listM123359Q = JsonParser.m123359Q(json, "transition_triggers", DivTransitionTrigger.INSTANCE.m129400a(), DivGifImage.f138974m0, logger, env);
            List listM123362T9 = JsonParser.m123362T(json, "variable_triggers", DivTrigger.INSTANCE.m129410b(), logger, env);
            List listM123362T10 = JsonParser.m123362T(json, "variables", DivVariable.INSTANCE.m129469b(), logger, env);
            Expression expressionM123356N6 = JsonParser.m123356N(json, "visibility", DivVisibility.INSTANCE.m129679a(), logger, env, DivGifImage.f138963b0, DivGifImage.f138970i0);
            if (expressionM123356N6 == null) {
                expressionM123356N6 = DivGifImage.f138963b0;
            }
            DivVisibilityAction.Companion companion7 = DivVisibilityAction.INSTANCE;
            DivVisibilityAction divVisibilityAction = (DivVisibilityAction) JsonParser.m123345C(json, "visibility_action", companion7.m129697b(), logger, env);
            List listM123362T11 = JsonParser.m123362T(json, "visibility_actions", companion7.m129697b(), logger, env);
            DivSize divSize3 = (DivSize) JsonParser.m123345C(json, "width", companion4.m128100b(), logger, env);
            if (divSize3 == null) {
                divSize3 = DivGifImage.f138964c0;
            }
            Intrinsics.m151743i(divSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
            return new DivGifImage(divAccessibility, divAction, divAnimation2, listM123362T, expressionM123355M, expressionM123355M2, expression, divAspect, listM123362T2, divBorder, expressionM123353K, expression2, expression3, listM123362T3, listM123362T4, listM123362T5, divFocus, expressionM123385w, divSize2, str, divLayoutProvider, listM123362T6, divEdgeInsets, divEdgeInsets2, expression4, expression5, expressionM123352J, expressionM123352J2, expressionM123353K2, expression6, listM123362T7, listM123362T8, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123359Q, listM123362T9, listM123362T10, expressionM123356N6, divVisibilityAction, listM123362T11, divSize3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        Expression expressionM124188a = companion.m124188a(100L);
        Expression expressionM124188a2 = companion.m124188a(Double.valueOf(0.6d));
        Expression expressionM124188a3 = companion.m124188a(DivAnimation.Name.FADE);
        Double dValueOf = Double.valueOf(1.0d);
        f138955T = new DivAnimation(expressionM124188a, expressionM124188a2, null, null, expressionM124188a3, null, null, companion.m124188a(dValueOf), 108, null);
        f138956U = companion.m124188a(dValueOf);
        f138957V = companion.m124188a(DivAlignmentHorizontal.CENTER);
        f138958W = companion.m124188a(DivAlignmentVertical.CENTER);
        f138959X = new DivSize.WrapContent(new DivWrapContentSize(null, null, null == true ? 1 : 0, 7, null));
        f138960Y = companion.m124188a(335544320);
        f138961Z = companion.m124188a(Boolean.FALSE);
        f138962a0 = companion.m124188a(DivImageScale.FILL);
        f138963b0 = companion.m124188a(DivVisibility.VISIBLE);
        f138964c0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f138965d0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGifImage$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f138966e0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGifImage$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f138967f0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGifImage$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f138968g0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGifImage$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f138969h0 = companion2.m123481a(ArraysKt.m150994p0(DivImageScale.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGifImage$Companion$TYPE_HELPER_SCALE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivImageScale);
            }
        });
        f138970i0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGifImage$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f138971j0 = new ValueValidator() { // from class: com.yandex.div2.a5
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGifImage.m126115F(((Double) obj).doubleValue());
            }
        };
        f138972k0 = new ValueValidator() { // from class: com.yandex.div2.b5
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGifImage.m126116G(((Long) obj).longValue());
            }
        };
        f138973l0 = new ValueValidator() { // from class: com.yandex.div2.c5
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGifImage.m126117H(((Long) obj).longValue());
            }
        };
        f138974m0 = new ListValidator() { // from class: com.yandex.div2.d5
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivGifImage.m126118I(list);
            }
        };
        f138975n0 = new Function2<ParsingEnvironment, JSONObject, DivGifImage>() { // from class: com.yandex.div2.DivGifImage$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivGifImage invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivGifImage.INSTANCE.m126143a(env, it);
            }
        };
    }

    public DivGifImage(DivAccessibility divAccessibility, DivAction divAction, DivAnimation actionAnimation, List list, Expression expression, Expression expression2, Expression alpha, DivAspect divAspect, List list2, DivBorder divBorder, Expression expression3, Expression contentAlignmentHorizontal, Expression contentAlignmentVertical, List list3, List list4, List list5, DivFocus divFocus, Expression gifUrl, DivSize height, String str, DivLayoutProvider divLayoutProvider, List list6, DivEdgeInsets divEdgeInsets, DivEdgeInsets divEdgeInsets2, Expression placeholderColor, Expression preloadRequired, Expression expression4, Expression expression5, Expression expression6, Expression scale, List list7, List list8, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list9, List list10, List list11, Expression visibility, DivVisibilityAction divVisibilityAction, List list12, DivSize width) {
        Intrinsics.m151744j(actionAnimation, "actionAnimation");
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(contentAlignmentHorizontal, "contentAlignmentHorizontal");
        Intrinsics.m151744j(contentAlignmentVertical, "contentAlignmentVertical");
        Intrinsics.m151744j(gifUrl, "gifUrl");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(placeholderColor, "placeholderColor");
        Intrinsics.m151744j(preloadRequired, "preloadRequired");
        Intrinsics.m151744j(scale, "scale");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        this.accessibility = divAccessibility;
        this.action = divAction;
        this.actionAnimation = actionAnimation;
        this.actions = list;
        this.alignmentHorizontal = expression;
        this.alignmentVertical = expression2;
        this.alpha = alpha;
        this.aspect = divAspect;
        this.background = list2;
        this.border = divBorder;
        this.columnSpan = expression3;
        this.contentAlignmentHorizontal = contentAlignmentHorizontal;
        this.contentAlignmentVertical = contentAlignmentVertical;
        this.disappearActions = list3;
        this.doubletapActions = list4;
        this.extensions = list5;
        this.focus = divFocus;
        this.gifUrl = gifUrl;
        this.height = height;
        this.id = str;
        this.layoutProvider = divLayoutProvider;
        this.longtapActions = list6;
        this.margins = divEdgeInsets;
        this.paddings = divEdgeInsets2;
        this.placeholderColor = placeholderColor;
        this.preloadRequired = preloadRequired;
        this.preview = expression4;
        this.reuseId = expression5;
        this.rowSpan = expression6;
        this.scale = scale;
        this.selectedActions = list7;
        this.tooltips = list8;
        this.transform = divTransform;
        this.transitionChange = divChangeTransition;
        this.transitionIn = divAppearanceTransition;
        this.transitionOut = divAppearanceTransition2;
        this.transitionTriggers = list9;
        this.variableTriggers = list10;
        this.variables = list11;
        this.visibility = visibility;
        this.visibilityAction = divVisibilityAction;
        this.visibilityActions = list12;
        this.width = width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final boolean m126115F(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final boolean m126116G(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m126117H(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final boolean m126118I(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ DivGifImage m126139e0(DivGifImage divGifImage, DivAccessibility divAccessibility, DivAction divAction, DivAnimation divAnimation, List list, Expression expression, Expression expression2, Expression expression3, DivAspect divAspect, List list2, DivBorder divBorder, Expression expression4, Expression expression5, Expression expression6, List list3, List list4, List list5, DivFocus divFocus, Expression expression7, DivSize divSize, String str, DivLayoutProvider divLayoutProvider, List list6, DivEdgeInsets divEdgeInsets, DivEdgeInsets divEdgeInsets2, Expression expression8, Expression expression9, Expression expression10, Expression expression11, Expression expression12, Expression expression13, List list7, List list8, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list9, List list10, List list11, Expression expression14, DivVisibilityAction divVisibilityAction, List list12, DivSize divSize2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        DivAccessibility accessibility = (i3 & 1) != 0 ? divGifImage.getAccessibility() : divAccessibility;
        DivAction divAction2 = (i3 & 2) != 0 ? divGifImage.action : divAction;
        DivAnimation divAnimation2 = (i3 & 4) != 0 ? divGifImage.actionAnimation : divAnimation;
        List list13 = (i3 & 8) != 0 ? divGifImage.actions : list;
        Expression alignmentHorizontal = (i3 & 16) != 0 ? divGifImage.getAlignmentHorizontal() : expression;
        Expression alignmentVertical = (i3 & 32) != 0 ? divGifImage.getAlignmentVertical() : expression2;
        Expression alpha = (i3 & 64) != 0 ? divGifImage.getAlpha() : expression3;
        DivAspect divAspect2 = (i3 & 128) != 0 ? divGifImage.aspect : divAspect;
        List background = (i3 & 256) != 0 ? divGifImage.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : list2;
        DivBorder border = (i3 & 512) != 0 ? divGifImage.getBorder() : divBorder;
        Expression columnSpan = (i3 & 1024) != 0 ? divGifImage.getColumnSpan() : expression4;
        Expression expression15 = (i3 & C13781a.f101803n) != 0 ? divGifImage.contentAlignmentHorizontal : expression5;
        Expression expression16 = (i3 & 4096) != 0 ? divGifImage.contentAlignmentVertical : expression6;
        List disappearActions = (i3 & Segment.SIZE) != 0 ? divGifImage.getDisappearActions() : list3;
        List list14 = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divGifImage.doubletapActions : list4;
        List extensions = (i3 & 32768) != 0 ? divGifImage.getExtensions() : list5;
        DivFocus focus = (i3 & 65536) != 0 ? divGifImage.getFocus() : divFocus;
        List list15 = list14;
        Expression expression17 = (i3 & 131072) != 0 ? divGifImage.gifUrl : expression7;
        DivSize height = (i3 & 262144) != 0 ? divGifImage.getHeight() : divSize;
        String id = (i3 & 524288) != 0 ? divGifImage.getId() : str;
        DivLayoutProvider layoutProvider = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divGifImage.getLayoutProvider() : divLayoutProvider;
        Expression expression18 = expression17;
        List list16 = (i3 & 2097152) != 0 ? divGifImage.longtapActions : list6;
        return divGifImage.m126140d0(accessibility, divAction2, divAnimation2, list13, alignmentHorizontal, alignmentVertical, alpha, divAspect2, background, border, columnSpan, expression15, expression16, disappearActions, list15, extensions, focus, expression18, height, id, layoutProvider, list16, (i3 & 4194304) != 0 ? divGifImage.getMargins() : divEdgeInsets, (i3 & 8388608) != 0 ? divGifImage.getPaddings() : divEdgeInsets2, (i3 & 16777216) != 0 ? divGifImage.placeholderColor : expression8, (i3 & 33554432) != 0 ? divGifImage.preloadRequired : expression9, (i3 & 67108864) != 0 ? divGifImage.preview : expression10, (i3 & 134217728) != 0 ? divGifImage.getReuseId() : expression11, (i3 & DriveFile.MODE_READ_ONLY) != 0 ? divGifImage.getRowSpan() : expression12, (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? divGifImage.scale : expression13, (i3 & 1073741824) != 0 ? divGifImage.getSelectedActions() : list7, (i3 & Integer.MIN_VALUE) != 0 ? divGifImage.getTooltips() : list8, (i4 & 1) != 0 ? divGifImage.getTransform() : divTransform, (i4 & 2) != 0 ? divGifImage.getTransitionChange() : divChangeTransition, (i4 & 4) != 0 ? divGifImage.getTransitionIn() : divAppearanceTransition, (i4 & 8) != 0 ? divGifImage.getTransitionOut() : divAppearanceTransition2, (i4 & 16) != 0 ? divGifImage.getTransitionTriggers() : list9, (i4 & 32) != 0 ? divGifImage.getVariableTriggers() : list10, (i4 & 64) != 0 ? divGifImage.getVariables() : list11, (i4 & 128) != 0 ? divGifImage.getVisibility() : expression14, (i4 & 256) != 0 ? divGifImage.getVisibilityAction() : divVisibilityAction, (i4 & 512) != 0 ? divGifImage.getVisibilityActions() : list12, (i4 & 1024) != 0 ? divGifImage.getWidth() : divSize2);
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
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode();
        DivAccessibility accessibility = getAccessibility();
        int iMo122799c11 = 0;
        int iMo122799c12 = iHashCode + (accessibility != null ? accessibility.mo122799c() : 0);
        DivAction divAction = this.action;
        int iMo122799c13 = iMo122799c12 + (divAction != null ? divAction.mo122799c() : 0) + this.actionAnimation.mo122799c();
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
        int i3 = iMo122799c13 + iMo122799c;
        Expression alignmentHorizontal = getAlignmentHorizontal();
        int iHashCode2 = i3 + (alignmentHorizontal != null ? alignmentHorizontal.hashCode() : 0);
        Expression alignmentVertical = getAlignmentVertical();
        int iHashCode3 = iHashCode2 + (alignmentVertical != null ? alignmentVertical.hashCode() : 0) + getAlpha().hashCode();
        DivAspect divAspect = this.aspect;
        int iMo122799c14 = iHashCode3 + (divAspect != null ? divAspect.mo122799c() : 0);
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
        int i4 = iMo122799c14 + iMo122799c2;
        DivBorder border = getBorder();
        int iMo122799c15 = i4 + (border != null ? border.mo122799c() : 0);
        Expression columnSpan = getColumnSpan();
        int iHashCode4 = iMo122799c15 + (columnSpan != null ? columnSpan.hashCode() : 0) + this.contentAlignmentHorizontal.hashCode() + this.contentAlignmentVertical.hashCode();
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
        DivFocus focus = getFocus();
        int iMo122799c16 = i7 + (focus != null ? focus.mo122799c() : 0) + this.gifUrl.hashCode() + getHeight().mo122799c();
        String id = getId();
        int iHashCode5 = iMo122799c16 + (id != null ? id.hashCode() : 0);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        int iMo122799c17 = iHashCode5 + (layoutProvider != null ? layoutProvider.mo122799c() : 0);
        List list3 = this.longtapActions;
        if (list3 != null) {
            Iterator it6 = list3.iterator();
            iMo122799c6 = 0;
            while (it6.hasNext()) {
                iMo122799c6 += ((DivAction) it6.next()).mo122799c();
            }
        } else {
            iMo122799c6 = 0;
        }
        int i8 = iMo122799c17 + iMo122799c6;
        DivEdgeInsets margins = getMargins();
        int iMo122799c18 = i8 + (margins != null ? margins.mo122799c() : 0);
        DivEdgeInsets paddings = getPaddings();
        int iMo122799c19 = iMo122799c18 + (paddings != null ? paddings.mo122799c() : 0) + this.placeholderColor.hashCode() + this.preloadRequired.hashCode();
        Expression expression = this.preview;
        int iHashCode6 = iMo122799c19 + (expression != null ? expression.hashCode() : 0);
        Expression reuseId = getReuseId();
        int iHashCode7 = iHashCode6 + (reuseId != null ? reuseId.hashCode() : 0);
        Expression rowSpan = getRowSpan();
        int iHashCode8 = iHashCode7 + (rowSpan != null ? rowSpan.hashCode() : 0) + this.scale.hashCode();
        List selectedActions = getSelectedActions();
        if (selectedActions != null) {
            Iterator it7 = selectedActions.iterator();
            iMo122799c7 = 0;
            while (it7.hasNext()) {
                iMo122799c7 += ((DivAction) it7.next()).mo122799c();
            }
        } else {
            iMo122799c7 = 0;
        }
        int i9 = iHashCode8 + iMo122799c7;
        List tooltips = getTooltips();
        if (tooltips != null) {
            Iterator it8 = tooltips.iterator();
            iMo122799c8 = 0;
            while (it8.hasNext()) {
                iMo122799c8 += ((DivTooltip) it8.next()).mo122799c();
            }
        } else {
            iMo122799c8 = 0;
        }
        int i10 = i9 + iMo122799c8;
        DivTransform transform = getTransform();
        int iMo122799c20 = i10 + (transform != null ? transform.mo122799c() : 0);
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
            Iterator it9 = variableTriggers.iterator();
            iMo122799c9 = 0;
            while (it9.hasNext()) {
                iMo122799c9 += ((DivTrigger) it9.next()).mo122799c();
            }
        } else {
            iMo122799c9 = 0;
        }
        int i11 = iHashCode9 + iMo122799c9;
        List variables = getVariables();
        if (variables != null) {
            Iterator it10 = variables.iterator();
            iMo122799c10 = 0;
            while (it10.hasNext()) {
                iMo122799c10 += ((DivVariable) it10.next()).mo122799c();
            }
        } else {
            iMo122799c10 = 0;
        }
        int iHashCode10 = i11 + iMo122799c10 + getVisibility().hashCode();
        DivVisibilityAction visibilityAction = getVisibilityAction();
        int iMo122799c24 = iHashCode10 + (visibilityAction != null ? visibilityAction.mo122799c() : 0);
        List visibilityActions = getVisibilityActions();
        if (visibilityActions != null) {
            Iterator it11 = visibilityActions.iterator();
            while (it11.hasNext()) {
                iMo122799c11 += ((DivVisibilityAction) it11.next()).mo122799c();
            }
        }
        int iMo122799c25 = iMo122799c24 + iMo122799c11 + getWidth().mo122799c();
        this._hash = Integer.valueOf(iMo122799c25);
        return iMo122799c25;
    }

    @Override // com.yandex.div2.DivBase
    /* JADX INFO: renamed from: d, reason: from getter */
    public DivTransform getTransform() {
        return this.transform;
    }

    /* JADX INFO: renamed from: d0 */
    public DivGifImage m126140d0(DivAccessibility accessibility, DivAction action, DivAnimation actionAnimation, List actions, Expression alignmentHorizontal, Expression alignmentVertical, Expression alpha, DivAspect aspect, List background, DivBorder border, Expression columnSpan, Expression contentAlignmentHorizontal, Expression contentAlignmentVertical, List disappearActions, List doubletapActions, List extensions, DivFocus focus, Expression gifUrl, DivSize height, String id, DivLayoutProvider layoutProvider, List longtapActions, DivEdgeInsets margins, DivEdgeInsets paddings, Expression placeholderColor, Expression preloadRequired, Expression preview, Expression reuseId, Expression rowSpan, Expression scale, List selectedActions, List tooltips, DivTransform transform, DivChangeTransition transitionChange, DivAppearanceTransition transitionIn, DivAppearanceTransition transitionOut, List transitionTriggers, List variableTriggers, List variables, Expression visibility, DivVisibilityAction visibilityAction, List visibilityActions, DivSize width) {
        Intrinsics.m151744j(actionAnimation, "actionAnimation");
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(contentAlignmentHorizontal, "contentAlignmentHorizontal");
        Intrinsics.m151744j(contentAlignmentVertical, "contentAlignmentVertical");
        Intrinsics.m151744j(gifUrl, "gifUrl");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(placeholderColor, "placeholderColor");
        Intrinsics.m151744j(preloadRequired, "preloadRequired");
        Intrinsics.m151744j(scale, "scale");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        return new DivGifImage(accessibility, action, actionAnimation, actions, alignmentHorizontal, alignmentVertical, alpha, aspect, background, border, columnSpan, contentAlignmentHorizontal, contentAlignmentVertical, disappearActions, doubletapActions, extensions, focus, gifUrl, height, id, layoutProvider, longtapActions, margins, paddings, placeholderColor, preloadRequired, preview, reuseId, rowSpan, scale, selectedActions, tooltips, transform, transitionChange, transitionIn, transitionOut, transitionTriggers, variableTriggers, variables, visibility, visibilityAction, visibilityActions, width);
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
    public /* synthetic */ int m126142g0() {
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
        DivAction divAction = this.action;
        if (divAction != null) {
            jSONObject.put("action", divAction.mo124139u());
        }
        DivAnimation divAnimation = this.actionAnimation;
        if (divAnimation != null) {
            jSONObject.put("action_animation", divAnimation.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "actions", this.actions);
        JsonParserKt.m123403j(jSONObject, "alignment_horizontal", getAlignmentHorizontal(), new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivGifImage$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "alignment_vertical", getAlignmentVertical(), new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivGifImage$writeToJSON$2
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
        JsonParserKt.m123399f(jSONObject, C23480G2.f163257g, getIo.appmetrica.analytics.impl.G2.g java.lang.String());
        DivBorder border = getBorder();
        if (border != null) {
            jSONObject.put("border", border.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "column_span", getColumnSpan());
        JsonParserKt.m123403j(jSONObject, "content_alignment_horizontal", this.contentAlignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivGifImage$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "content_alignment_vertical", this.contentAlignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivGifImage$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonParserKt.m123399f(jSONObject, "disappear_actions", getDisappearActions());
        JsonParserKt.m123399f(jSONObject, "doubletap_actions", this.doubletapActions);
        JsonParserKt.m123399f(jSONObject, "extensions", getExtensions());
        DivFocus focus = getFocus();
        if (focus != null) {
            jSONObject.put("focus", focus.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, CampaignEx.JSON_KEY_GIF_URL, this.gifUrl, ParsingConvertersKt.m123469g());
        DivSize height = getHeight();
        if (height != null) {
            jSONObject.put("height", height.mo124139u());
        }
        JsonParserKt.m123401h(jSONObject, "id", getId(), null, 4, null);
        DivLayoutProvider layoutProvider = getLayoutProvider();
        if (layoutProvider != null) {
            jSONObject.put("layout_provider", layoutProvider.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "longtap_actions", this.longtapActions);
        DivEdgeInsets margins = getMargins();
        if (margins != null) {
            jSONObject.put("margins", margins.mo124139u());
        }
        DivEdgeInsets paddings = getPaddings();
        if (paddings != null) {
            jSONObject.put("paddings", paddings.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, "placeholder_color", this.placeholderColor, ParsingConvertersKt.m123464b());
        JsonParserKt.m123402i(jSONObject, "preload_required", this.preloadRequired);
        JsonParserKt.m123402i(jSONObject, "preview", this.preview);
        JsonParserKt.m123402i(jSONObject, "reuse_id", getReuseId());
        JsonParserKt.m123402i(jSONObject, "row_span", getRowSpan());
        JsonParserKt.m123403j(jSONObject, "scale", this.scale, new Function1<DivImageScale, String>() { // from class: com.yandex.div2.DivGifImage$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivImageScale v2) {
                Intrinsics.m151744j(v2, "v");
                return DivImageScale.INSTANCE.m126491b(v2);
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
        JsonParserKt.m123400g(jSONObject, "transition_triggers", getTransitionTriggers(), new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivGifImage$writeToJSON$6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "gif", null, 4, null);
        JsonParserKt.m123399f(jSONObject, "variable_triggers", getVariableTriggers());
        JsonParserKt.m123399f(jSONObject, "variables", getVariables());
        JsonParserKt.m123403j(jSONObject, "visibility", getVisibility(), new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivGifImage$writeToJSON$7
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
