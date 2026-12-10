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
@Metadata(m150670d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b^\b\u0016\u0018\u0000 ´\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\bµ\u0001¶\u0001·\u0001¸\u0001B§\u0005\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\f\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\f\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\f\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\n\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\n\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\n\u0012\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\f\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u0002090\f\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u000107\u0012\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\f\u0012\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\f\u0012\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u000104\u0012\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\n\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010F\u0012\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\n\u0012\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\n\u0012\u0010\b\u0002\u0010N\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010\n\u0012\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\f\u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010Q\u0012\u0010\b\u0002\u0010S\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010\n\u0012\b\b\u0002\u0010T\u001a\u00020(¢\u0006\u0004\bU\u0010VJ\u000f\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020WH\u0016¢\u0006\u0004\bZ\u0010YJ\u000f\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J\u00ad\u0005\u0010^\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\f2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\f2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\f2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\n2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\n2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010)\u001a\u00020(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\n2\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\f2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u0002090\f2\n\b\u0002\u0010;\u001a\u0004\u0018\u0001072\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\f2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\f2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\n\b\u0002\u0010?\u001a\u0004\u0018\u0001042\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\n2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010F2\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\n2\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\n2\u0010\b\u0002\u0010N\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010\n2\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\f2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010Q2\u0010\b\u0002\u0010S\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010\n2\b\b\u0002\u0010T\u001a\u00020(H\u0016¢\u0006\u0004\b^\u0010_R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u0010fR\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010j\u001a\u0004\bn\u0010lR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010j\u001a\u0004\b`\u0010lR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010h\u001a\u0004\bd\u0010sR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010jR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bx\u0010j\u001a\u0004\bm\u0010lR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010jR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bz\u0010jR\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b{\u0010h\u001a\u0004\b{\u0010sR\u001c\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b|\u0010hR\"\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b}\u0010h\u001a\u0004\b}\u0010sR\u001d\u0010'\u001a\u0004\u0018\u00010&8\u0016X\u0096\u0004¢\u0006\r\n\u0004\bn\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001d\u0010)\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001f\u0010+\u001a\u0004\u0018\u00010*8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bb\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010-\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\\\u0010\u0087\u0001R\u001d\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010hR\u001b\u00101\u001a\b\u0012\u0004\u0012\u0002000\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010jR \u00103\u001a\u0004\u0018\u0001028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008a\u0001\u0010\u008c\u0001R\u0018\u00105\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001d\u00106\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010hR\u001e\u00108\u001a\u0004\u0018\u0001078\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\bv\u0010\u0090\u0001\u001a\u0005\bp\u0010\u0091\u0001R\u001b\u0010:\u001a\b\u0012\u0004\u0012\u0002090\f8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010jR \u0010;\u001a\u0004\u0018\u0001078\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0090\u0001\u001a\u0006\b\u0088\u0001\u0010\u0091\u0001R#\u0010<\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0094\u0001\u0010j\u001a\u0004\bt\u0010lR#\u0010=\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0095\u0001\u0010j\u001a\u0004\br\u0010lR$\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010h\u001a\u0005\b\u0089\u0001\u0010sR\u0018\u0010?\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u008e\u0001R#\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u0098\u0001\u0010h\u001a\u0004\bx\u0010sR\u001f\u0010C\u001a\u0004\u0018\u00010B8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0005\bg\u0010\u009b\u0001R\u001f\u0010E\u001a\u0004\u0018\u00010D8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0005\bz\u0010\u009e\u0001R \u0010G\u001a\u0004\u0018\u00010F8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b\u008f\u0001\u0010¡\u0001R\u001f\u0010H\u001a\u0004\u0018\u00010F8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b¢\u0001\u0010 \u0001\u001a\u0005\by\u0010¡\u0001R#\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b£\u0001\u0010h\u001a\u0004\b|\u0010sR$\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b¤\u0001\u0010h\u001a\u0005\b¥\u0001\u0010sR#\u0010N\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b¦\u0001\u0010h\u001a\u0004\bo\u0010sR\"\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\f8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b§\u0001\u0010j\u001a\u0005\b¨\u0001\u0010lR \u0010R\u001a\u0004\u0018\u00010Q8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b\u008d\u0001\u0010«\u0001R#\u0010S\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b¬\u0001\u0010h\u001a\u0004\bi\u0010sR\u001e\u0010T\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010\u0081\u0001\u001a\u0006\b®\u0001\u0010\u0083\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010W8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001b\u0010³\u0001\u001a\u0004\u0018\u00010W8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001¨\u0006¹\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivContainer;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "Lcom/yandex/div2/DivAction;", "action", "Lcom/yandex/div2/DivAnimation;", "actionAnimation", "", "actions", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "alignmentVertical", "", "alpha", "Lcom/yandex/div2/DivAspect;", "aspect", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, "Lcom/yandex/div2/DivBorder;", "border", "", "clipToBounds", "", "columnSpan", "Lcom/yandex/div2/DivContentAlignmentHorizontal;", "contentAlignmentHorizontal", "Lcom/yandex/div2/DivContentAlignmentVertical;", "contentAlignmentVertical", "Lcom/yandex/div2/DivDisappearAction;", "disappearActions", "doubletapActions", "Lcom/yandex/div2/DivExtension;", "extensions", "Lcom/yandex/div2/DivFocus;", "focus", "Lcom/yandex/div2/DivSize;", "height", "", "id", "Lcom/yandex/div2/DivCollectionItemBuilder;", "itemBuilder", "Lcom/yandex/div2/Div;", "items", "Lcom/yandex/div2/DivContainer$LayoutMode;", "layoutMode", "Lcom/yandex/div2/DivLayoutProvider;", "layoutProvider", "Lcom/yandex/div2/DivContainer$Separator;", "lineSeparator", "longtapActions", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "Lcom/yandex/div2/DivContainer$Orientation;", "orientation", "paddings", "reuseId", "rowSpan", "selectedActions", "separator", "Lcom/yandex/div2/DivTooltip;", "tooltips", "Lcom/yandex/div2/DivTransform;", "transform", "Lcom/yandex/div2/DivChangeTransition;", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransition;", "transitionIn", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", "Lcom/yandex/div2/DivTrigger;", "variableTriggers", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div2/DivVisibility;", "visibility", "Lcom/yandex/div2/DivVisibilityAction;", "visibilityAction", "visibilityActions", "width", "<init>", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div2/DivAction;Lcom/yandex/div2/DivAnimation;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAspect;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div2/DivCollectionItemBuilder;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivContainer$Separator;Ljava/util/List;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivContainer$Separator;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)V", "", "h0", "()I", "c", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "e0", "(Lcom/yandex/div2/DivAccessibility;Lcom/yandex/div2/DivAction;Lcom/yandex/div2/DivAnimation;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivAspect;Ljava/util/List;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivFocus;Lcom/yandex/div2/DivSize;Ljava/lang/String;Lcom/yandex/div2/DivCollectionItemBuilder;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivLayoutProvider;Lcom/yandex/div2/DivContainer$Separator;Ljava/util/List;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div2/DivContainer$Separator;Ljava/util/List;Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div2/DivAppearanceTransition;Lcom/yandex/div2/DivAppearanceTransition;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivVisibilityAction;Ljava/util/List;Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivContainer;", "a", "Lcom/yandex/div2/DivAccessibility;", "t", "()Lcom/yandex/div2/DivAccessibility;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivAction;", "Lcom/yandex/div2/DivAnimation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "e", "Lcom/yandex/div/json/expressions/Expression;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/json/expressions/Expression;", "f", "r", "g", "h", "Lcom/yandex/div2/DivAspect;", "i", "()Ljava/util/List;", "j", "Lcom/yandex/div2/DivBorder;", "A", "()Lcom/yandex/div2/DivBorder;", "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div2/DivFocus;", "s", "()Lcom/yandex/div2/DivFocus;", "Lcom/yandex/div2/DivSize;", "getHeight", "()Lcom/yandex/div2/DivSize;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/yandex/div2/DivCollectionItemBuilder;", "v", "w", "x", "Lcom/yandex/div2/DivLayoutProvider;", "()Lcom/yandex/div2/DivLayoutProvider;", "y", "Lcom/yandex/div2/DivContainer$Separator;", "z", "Lcom/yandex/div2/DivEdgeInsets;", "()Lcom/yandex/div2/DivEdgeInsets;", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "Lcom/yandex/div2/DivTransform;", "()Lcom/yandex/div2/DivTransform;", "J", "Lcom/yandex/div2/DivChangeTransition;", "()Lcom/yandex/div2/DivChangeTransition;", "K", "Lcom/yandex/div2/DivAppearanceTransition;", "()Lcom/yandex/div2/DivAppearanceTransition;", "L", "M", "N", "g0", "O", "P", "getVisibility", "Q", "Lcom/yandex/div2/DivVisibilityAction;", "()Lcom/yandex/div2/DivVisibilityAction;", "R", "S", "getWidth", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Integer;", "_propertiesHash", "U", "_hash", "V", "Companion", "LayoutMode", "Orientation", "Separator", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivContainer implements JSONSerializable, Hashable, DivBase {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: W */
    private static final DivAnimation f137578W;

    /* JADX INFO: renamed from: X */
    private static final Expression f137579X;

    /* JADX INFO: renamed from: Y */
    private static final Expression f137580Y;

    /* JADX INFO: renamed from: Z */
    private static final Expression f137581Z;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f137582a0;

    /* JADX INFO: renamed from: b0 */
    private static final DivSize.WrapContent f137583b0;

    /* JADX INFO: renamed from: c0 */
    private static final Expression f137584c0;

    /* JADX INFO: renamed from: d0 */
    private static final Expression f137585d0;

    /* JADX INFO: renamed from: e0 */
    private static final Expression f137586e0;

    /* JADX INFO: renamed from: f0 */
    private static final DivSize.MatchParent f137587f0;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f137588g0;

    /* JADX INFO: renamed from: h0 */
    private static final TypeHelper f137589h0;

    /* JADX INFO: renamed from: i0 */
    private static final TypeHelper f137590i0;

    /* JADX INFO: renamed from: j0 */
    private static final TypeHelper f137591j0;

    /* JADX INFO: renamed from: k0 */
    private static final TypeHelper f137592k0;

    /* JADX INFO: renamed from: l0 */
    private static final TypeHelper f137593l0;

    /* JADX INFO: renamed from: m0 */
    private static final TypeHelper f137594m0;

    /* JADX INFO: renamed from: n0 */
    private static final ValueValidator f137595n0;

    /* JADX INFO: renamed from: o0 */
    private static final ValueValidator f137596o0;

    /* JADX INFO: renamed from: p0 */
    private static final ValueValidator f137597p0;

    /* JADX INFO: renamed from: q0 */
    private static final ListValidator f137598q0;

    /* JADX INFO: renamed from: r0 */
    private static final Function2 f137599r0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final DivEdgeInsets margins;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Expression orientation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final DivEdgeInsets paddings;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Expression reuseId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Expression rowSpan;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final List selectedActions;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Separator separator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final List tooltips;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final DivTransform transform;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final DivChangeTransition transitionChange;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionIn;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final DivAppearanceTransition transitionOut;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final List transitionTriggers;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final List variableTriggers;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final List variables;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final Expression visibility;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final DivVisibilityAction visibilityAction;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final List visibilityActions;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final DivSize width;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private Integer _propertiesHash;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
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
    public final Expression clipToBounds;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Expression columnSpan;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Expression contentAlignmentHorizontal;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Expression contentAlignmentVertical;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final List disappearActions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final List doubletapActions;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final List extensions;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final DivFocus focus;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final DivSize height;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final DivCollectionItemBuilder itemBuilder;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final List items;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Expression layoutMode;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final DivLayoutProvider layoutProvider;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Separator lineSeparator;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final List longtapActions;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0011R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00190,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020 0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\"0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010/R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002060,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010/R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0011R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, m150671d2 = {"Lcom/yandex/div2/DivContainer$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivContainer;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivContainer;", "Lcom/yandex/div2/DivAnimation;", "ACTION_ANIMATION_DEFAULT_VALUE", "Lcom/yandex/div2/DivAnimation;", "Lcom/yandex/div/json/expressions/Expression;", "", "ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "CLIP_TO_BOUNDS_DEFAULT_VALUE", "", "COLUMN_SPAN_VALIDATOR", "Lcom/yandex/div2/DivContentAlignmentHorizontal;", "CONTENT_ALIGNMENT_HORIZONTAL_DEFAULT_VALUE", "Lcom/yandex/div2/DivContentAlignmentVertical;", "CONTENT_ALIGNMENT_VERTICAL_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$WrapContent;", "Lcom/yandex/div2/DivContainer$LayoutMode;", "LAYOUT_MODE_DEFAULT_VALUE", "Lcom/yandex/div2/DivContainer$Orientation;", "ORIENTATION_DEFAULT_VALUE", "ROW_SPAN_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "Lcom/yandex/div2/DivTransitionTrigger;", "TRANSITION_TRIGGERS_VALIDATOR", "Lcom/yandex/div/internal/parser/ListValidator;", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "TYPE_HELPER_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAlignmentVertical;", "TYPE_HELPER_ALIGNMENT_VERTICAL", "TYPE_HELPER_CONTENT_ALIGNMENT_HORIZONTAL", "TYPE_HELPER_CONTENT_ALIGNMENT_VERTICAL", "TYPE_HELPER_LAYOUT_MODE", "TYPE_HELPER_ORIENTATION", "Lcom/yandex/div2/DivVisibility;", "TYPE_HELPER_VISIBILITY", "VISIBILITY_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "WIDTH_DEFAULT_VALUE", "Lcom/yandex/div2/DivSize$MatchParent;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivContainer m125151a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivAccessibility divAccessibility = (DivAccessibility) JsonParser.m123345C(json, "accessibility", DivAccessibility.INSTANCE.m124609b(), logger, env);
            DivAction.Companion companion = DivAction.INSTANCE;
            DivAction divAction = (DivAction) JsonParser.m123345C(json, "action", companion.m124647b(), logger, env);
            DivAnimation divAnimation = (DivAnimation) JsonParser.m123345C(json, "action_animation", DivAnimation.INSTANCE.m124812b(), logger, env);
            if (divAnimation == null) {
                divAnimation = DivContainer.f137578W;
            }
            DivAnimation divAnimation2 = divAnimation;
            Intrinsics.m151743i(divAnimation2, "JsonParser.readOptional(…N_ANIMATION_DEFAULT_VALUE");
            List listM123362T = JsonParser.m123362T(json, "actions", companion.m124647b(), logger, env);
            Expression expressionM123355M = JsonParser.m123355M(json, "alignment_horizontal", DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, DivContainer.f137588g0);
            Expression expressionM123355M2 = JsonParser.m123355M(json, "alignment_vertical", DivAlignmentVertical.INSTANCE.m124794a(), logger, env, DivContainer.f137589h0);
            Expression expressionM123354L = JsonParser.m123354L(json, "alpha", ParsingConvertersKt.m123465c(), DivContainer.f137595n0, logger, env, DivContainer.f137579X, TypeHelpersKt.f135654d);
            if (expressionM123354L == null) {
                expressionM123354L = DivContainer.f137579X;
            }
            Expression expression = expressionM123354L;
            DivAspect divAspect = (DivAspect) JsonParser.m123345C(json, "aspect", DivAspect.INSTANCE.m124902b(), logger, env);
            List listM123362T2 = JsonParser.m123362T(json, C23480G2.f163257g, DivBackground.INSTANCE.m124916b(), logger, env);
            DivBorder divBorder = (DivBorder) JsonParser.m123345C(json, "border", DivBorder.INSTANCE.m124987b(), logger, env);
            Expression expressionM123356N = JsonParser.m123356N(json, "clip_to_bounds", ParsingConvertersKt.m123463a(), logger, env, DivContainer.f137580Y, TypeHelpersKt.f135651a);
            if (expressionM123356N == null) {
                expressionM123356N = DivContainer.f137580Y;
            }
            Expression expression2 = expressionM123356N;
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivContainer.f137596o0;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Expression expressionM123353K = JsonParser.m123353K(json, "column_span", function1M123466d, valueValidator, logger, env, typeHelper);
            Expression expressionM123356N2 = JsonParser.m123356N(json, "content_alignment_horizontal", DivContentAlignmentHorizontal.INSTANCE.m125302a(), logger, env, DivContainer.f137581Z, DivContainer.f137590i0);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivContainer.f137581Z;
            }
            Expression expression3 = expressionM123356N2;
            Expression expressionM123356N3 = JsonParser.m123356N(json, "content_alignment_vertical", DivContentAlignmentVertical.INSTANCE.m125308a(), logger, env, DivContainer.f137582a0, DivContainer.f137591j0);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivContainer.f137582a0;
            }
            Expression expression4 = expressionM123356N3;
            List listM123362T3 = JsonParser.m123362T(json, "disappear_actions", DivDisappearAction.INSTANCE.m125563b(), logger, env);
            List listM123362T4 = JsonParser.m123362T(json, "doubletap_actions", companion.m124647b(), logger, env);
            List listM123362T5 = JsonParser.m123362T(json, "extensions", DivExtension.INSTANCE.m125703b(), logger, env);
            DivFocus divFocus = (DivFocus) JsonParser.m123345C(json, "focus", DivFocus.INSTANCE.m125877b(), logger, env);
            DivSize.Companion companion2 = DivSize.INSTANCE;
            DivSize divSize = (DivSize) JsonParser.m123345C(json, "height", companion2.m128100b(), logger, env);
            if (divSize == null) {
                divSize = DivContainer.f137583b0;
            }
            DivSize divSize2 = divSize;
            Intrinsics.m151743i(divSize2, "JsonParser.readOptional(…) ?: HEIGHT_DEFAULT_VALUE");
            String str = (String) JsonParser.m123347E(json, "id", logger, env);
            DivCollectionItemBuilder divCollectionItemBuilder = (DivCollectionItemBuilder) JsonParser.m123345C(json, "item_builder", DivCollectionItemBuilder.INSTANCE.m125090b(), logger, env);
            List listM123362T6 = JsonParser.m123362T(json, "items", Div.INSTANCE.m124533b(), logger, env);
            Expression expressionM123356N4 = JsonParser.m123356N(json, "layout_mode", LayoutMode.INSTANCE.m125163a(), logger, env, DivContainer.f137584c0, DivContainer.f137592k0);
            if (expressionM123356N4 == null) {
                expressionM123356N4 = DivContainer.f137584c0;
            }
            Expression expression5 = expressionM123356N4;
            DivLayoutProvider divLayoutProvider = (DivLayoutProvider) JsonParser.m123345C(json, "layout_provider", DivLayoutProvider.INSTANCE.m127068b(), logger, env);
            Separator.Companion companion3 = Separator.INSTANCE;
            Separator separator = (Separator) JsonParser.m123345C(json, "line_separator", companion3.m125177b(), logger, env);
            List listM123362T7 = JsonParser.m123362T(json, "longtap_actions", companion.m124647b(), logger, env);
            DivEdgeInsets.Companion companion4 = DivEdgeInsets.INSTANCE;
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", companion4.m125648b(), logger, env);
            Expression expressionM123356N5 = JsonParser.m123356N(json, "orientation", Orientation.INSTANCE.m125169a(), logger, env, DivContainer.f137585d0, DivContainer.f137593l0);
            if (expressionM123356N5 == null) {
                expressionM123356N5 = DivContainer.f137585d0;
            }
            Expression expression6 = expressionM123356N5;
            DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) JsonParser.m123345C(json, "paddings", companion4.m125648b(), logger, env);
            Expression expressionM123352J = JsonParser.m123352J(json, "reuse_id", logger, env, TypeHelpersKt.f135653c);
            Expression expressionM123353K2 = JsonParser.m123353K(json, "row_span", ParsingConvertersKt.m123466d(), DivContainer.f137597p0, logger, env, typeHelper);
            List listM123362T8 = JsonParser.m123362T(json, "selected_actions", companion.m124647b(), logger, env);
            Separator separator2 = (Separator) JsonParser.m123345C(json, "separator", companion3.m125177b(), logger, env);
            List listM123362T9 = JsonParser.m123362T(json, "tooltips", DivTooltip.INSTANCE.m129346b(), logger, env);
            DivTransform divTransform = (DivTransform) JsonParser.m123345C(json, "transform", DivTransform.INSTANCE.m129380b(), logger, env);
            DivChangeTransition divChangeTransition = (DivChangeTransition) JsonParser.m123345C(json, "transition_change", DivChangeTransition.INSTANCE.m125061b(), logger, env);
            DivAppearanceTransition.Companion companion5 = DivAppearanceTransition.INSTANCE;
            DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_in", companion5.m124879b(), logger, env);
            DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) JsonParser.m123345C(json, "transition_out", companion5.m124879b(), logger, env);
            List listM123359Q = JsonParser.m123359Q(json, "transition_triggers", DivTransitionTrigger.INSTANCE.m129400a(), DivContainer.f137598q0, logger, env);
            List listM123362T10 = JsonParser.m123362T(json, "variable_triggers", DivTrigger.INSTANCE.m129410b(), logger, env);
            List listM123362T11 = JsonParser.m123362T(json, "variables", DivVariable.INSTANCE.m129469b(), logger, env);
            Expression expressionM123356N6 = JsonParser.m123356N(json, "visibility", DivVisibility.INSTANCE.m129679a(), logger, env, DivContainer.f137586e0, DivContainer.f137594m0);
            if (expressionM123356N6 == null) {
                expressionM123356N6 = DivContainer.f137586e0;
            }
            DivVisibilityAction.Companion companion6 = DivVisibilityAction.INSTANCE;
            DivVisibilityAction divVisibilityAction = (DivVisibilityAction) JsonParser.m123345C(json, "visibility_action", companion6.m129697b(), logger, env);
            List listM123362T12 = JsonParser.m123362T(json, "visibility_actions", companion6.m129697b(), logger, env);
            DivSize divSize3 = (DivSize) JsonParser.m123345C(json, "width", companion2.m128100b(), logger, env);
            if (divSize3 == null) {
                divSize3 = DivContainer.f137587f0;
            }
            Intrinsics.m151743i(divSize3, "JsonParser.readOptional(…v) ?: WIDTH_DEFAULT_VALUE");
            return new DivContainer(divAccessibility, divAction, divAnimation2, listM123362T, expressionM123355M, expressionM123355M2, expression, divAspect, listM123362T2, divBorder, expression2, expressionM123353K, expression3, expression4, listM123362T3, listM123362T4, listM123362T5, divFocus, divSize2, str, divCollectionItemBuilder, listM123362T6, expression5, divLayoutProvider, separator, listM123362T7, divEdgeInsets, expression6, divEdgeInsets2, expressionM123352J, expressionM123353K2, listM123362T8, separator2, listM123362T9, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123359Q, listM123362T10, listM123362T11, expressionM123356N6, divVisibilityAction, listM123362T12, divSize3);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div2/DivContainer$LayoutMode;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Converter", "f", "g", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum LayoutMode {
        NO_WRAP("no_wrap"),
        WRAP("wrap");


        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        private static final Function1 f137656d = new Function1<String, LayoutMode>() { // from class: com.yandex.div2.DivContainer$LayoutMode$Converter$FROM_STRING$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivContainer.LayoutMode invoke(String string) {
                Intrinsics.m151744j(string, "string");
                DivContainer.LayoutMode layoutMode = DivContainer.LayoutMode.NO_WRAP;
                if (Intrinsics.m151739e(string, layoutMode.value)) {
                    return layoutMode;
                }
                DivContainer.LayoutMode layoutMode2 = DivContainer.LayoutMode.WRAP;
                if (Intrinsics.m151739e(string, layoutMode2.value)) {
                    return layoutMode2;
                }
                return null;
            }
        };

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String value;

        /* JADX INFO: renamed from: com.yandex.div2.DivContainer$LayoutMode$Converter, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivContainer$LayoutMode$Converter;", "", "<init>", "()V", "Lcom/yandex/div2/DivContainer$LayoutMode;", "obj", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivContainer$LayoutMode;)Ljava/lang/String;", "Lkotlin/Function1;", "FROM_STRING", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function1 m125163a() {
                return LayoutMode.f137656d;
            }

            /* JADX INFO: renamed from: b */
            public final String m125164b(LayoutMode obj) {
                Intrinsics.m151744j(obj, "obj");
                return obj.value;
            }
        }

        LayoutMode(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div2/DivContainer$Orientation;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Converter", "f", "g", "h", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum Orientation {
        VERTICAL("vertical"),
        HORIZONTAL("horizontal"),
        OVERLAP("overlap");


        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        private static final Function1 f137663d = new Function1<String, Orientation>() { // from class: com.yandex.div2.DivContainer$Orientation$Converter$FROM_STRING$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivContainer.Orientation invoke(String string) {
                Intrinsics.m151744j(string, "string");
                DivContainer.Orientation orientation = DivContainer.Orientation.VERTICAL;
                if (Intrinsics.m151739e(string, orientation.value)) {
                    return orientation;
                }
                DivContainer.Orientation orientation2 = DivContainer.Orientation.HORIZONTAL;
                if (Intrinsics.m151739e(string, orientation2.value)) {
                    return orientation2;
                }
                DivContainer.Orientation orientation3 = DivContainer.Orientation.OVERLAP;
                if (Intrinsics.m151739e(string, orientation3.value)) {
                    return orientation3;
                }
                return null;
            }
        };

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String value;

        /* JADX INFO: renamed from: com.yandex.div2.DivContainer$Orientation$Converter, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivContainer$Orientation$Converter;", "", "<init>", "()V", "Lcom/yandex/div2/DivContainer$Orientation;", "obj", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivContainer$Orientation;)Ljava/lang/String;", "Lkotlin/Function1;", "FROM_STRING", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function1 m125169a() {
                return Orientation.f137663d;
            }

            /* JADX INFO: renamed from: b */
            public final String m125170b(Orientation obj) {
                Intrinsics.m151744j(obj, "obj");
                return obj.value;
            }
        }

        Orientation(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fBM\b\u0007\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, m150671d2 = {"Lcom/yandex/div2/DivContainer$Separator;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivEdgeInsets;", "margins", "Lcom/yandex/div/json/expressions/Expression;", "", "showAtEnd", "showAtStart", "showBetween", "Lcom/yandex/div2/DivDrawable;", TtmlNode.TAG_STYLE, "<init>", "(Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivDrawable;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div2/DivEdgeInsets;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Lcom/yandex/div2/DivDrawable;", "f", "Ljava/lang/Integer;", "_hash", "g", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class Separator implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: h */
        private static final Expression f137671h;

        /* JADX INFO: renamed from: i */
        private static final Expression f137672i;

        /* JADX INFO: renamed from: j */
        private static final Expression f137673j;

        /* JADX INFO: renamed from: k */
        private static final Function2 f137674k;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DivEdgeInsets margins;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Expression showAtEnd;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Expression showAtStart;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Expression showBetween;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final DivDrawable style;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div2/DivContainer$Separator$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivContainer$Separator;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivContainer$Separator;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "SHOW_AT_END_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "SHOW_AT_START_DEFAULT_VALUE", "SHOW_BETWEEN_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Separator m125176a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, "margins", DivEdgeInsets.INSTANCE.m125648b(), logger, env);
                Function1 function1M123463a = ParsingConvertersKt.m123463a();
                Expression expression = Separator.f137671h;
                TypeHelper typeHelper = TypeHelpersKt.f135651a;
                Expression expressionM123356N = JsonParser.m123356N(json, "show_at_end", function1M123463a, logger, env, expression, typeHelper);
                if (expressionM123356N == null) {
                    expressionM123356N = Separator.f137671h;
                }
                Expression expression2 = expressionM123356N;
                Expression expressionM123356N2 = JsonParser.m123356N(json, "show_at_start", ParsingConvertersKt.m123463a(), logger, env, Separator.f137672i, typeHelper);
                if (expressionM123356N2 == null) {
                    expressionM123356N2 = Separator.f137672i;
                }
                Expression expression3 = expressionM123356N2;
                Expression expressionM123356N3 = JsonParser.m123356N(json, "show_between", ParsingConvertersKt.m123463a(), logger, env, Separator.f137673j, typeHelper);
                if (expressionM123356N3 == null) {
                    expressionM123356N3 = Separator.f137673j;
                }
                Expression expression4 = expressionM123356N3;
                Object objM123381s = JsonParser.m123381s(json, TtmlNode.TAG_STYLE, DivDrawable.INSTANCE.m125610b(), logger, env);
                Intrinsics.m151743i(objM123381s, "read(json, \"style\", DivD…ble.CREATOR, logger, env)");
                return new Separator(divEdgeInsets, expression2, expression3, expression4, (DivDrawable) objM123381s);
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m125177b() {
                return Separator.f137674k;
            }
        }

        static {
            Expression.Companion companion = Expression.INSTANCE;
            Boolean bool = Boolean.FALSE;
            f137671h = companion.m124188a(bool);
            f137672i = companion.m124188a(bool);
            f137673j = companion.m124188a(Boolean.TRUE);
            f137674k = new Function2<ParsingEnvironment, JSONObject, Separator>() { // from class: com.yandex.div2.DivContainer$Separator$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivContainer.Separator invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return DivContainer.Separator.INSTANCE.m125176a(env, it);
                }
            };
        }

        public Separator(DivEdgeInsets divEdgeInsets, Expression showAtEnd, Expression showAtStart, Expression showBetween, DivDrawable style) {
            Intrinsics.m151744j(showAtEnd, "showAtEnd");
            Intrinsics.m151744j(showAtStart, "showAtStart");
            Intrinsics.m151744j(showBetween, "showBetween");
            Intrinsics.m151744j(style, "style");
            this.margins = divEdgeInsets;
            this.showAtEnd = showAtEnd;
            this.showAtStart = showAtStart;
            this.showBetween = showBetween;
            this.style = style;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode();
            DivEdgeInsets divEdgeInsets = this.margins;
            int iMo122799c = iHashCode + (divEdgeInsets != null ? divEdgeInsets.mo122799c() : 0) + this.showAtEnd.hashCode() + this.showAtStart.hashCode() + this.showBetween.hashCode() + this.style.mo122799c();
            this._hash = Integer.valueOf(iMo122799c);
            return iMo122799c;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            DivEdgeInsets divEdgeInsets = this.margins;
            if (divEdgeInsets != null) {
                jSONObject.put("margins", divEdgeInsets.mo124139u());
            }
            JsonParserKt.m123402i(jSONObject, "show_at_end", this.showAtEnd);
            JsonParserKt.m123402i(jSONObject, "show_at_start", this.showAtStart);
            JsonParserKt.m123402i(jSONObject, "show_between", this.showBetween);
            DivDrawable divDrawable = this.style;
            if (divDrawable != null) {
                jSONObject.put(TtmlNode.TAG_STYLE, divDrawable.mo124139u());
            }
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
        f137578W = new DivAnimation(expressionM124188a, expressionM124188a2, null, null, expressionM124188a3, null, null, companion.m124188a(dValueOf), 108, null);
        f137579X = companion.m124188a(dValueOf);
        f137580Y = companion.m124188a(Boolean.TRUE);
        f137581Z = companion.m124188a(DivContentAlignmentHorizontal.START);
        f137582a0 = companion.m124188a(DivContentAlignmentVertical.TOP);
        f137583b0 = new DivSize.WrapContent(new DivWrapContentSize(null, null, null == true ? 1 : 0, 7, null));
        f137584c0 = companion.m124188a(LayoutMode.NO_WRAP);
        f137585d0 = companion.m124188a(Orientation.VERTICAL);
        f137586e0 = companion.m124188a(DivVisibility.VISIBLE);
        f137587f0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f137588g0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainer$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f137589h0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainer$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f137590i0 = companion2.m123481a(ArraysKt.m150994p0(DivContentAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainer$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivContentAlignmentHorizontal);
            }
        });
        f137591j0 = companion2.m123481a(ArraysKt.m150994p0(DivContentAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainer$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivContentAlignmentVertical);
            }
        });
        f137592k0 = companion2.m123481a(ArraysKt.m150994p0(LayoutMode.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainer$Companion$TYPE_HELPER_LAYOUT_MODE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivContainer.LayoutMode);
            }
        });
        f137593l0 = companion2.m123481a(ArraysKt.m150994p0(Orientation.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainer$Companion$TYPE_HELPER_ORIENTATION$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivContainer.Orientation);
            }
        });
        f137594m0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainer$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f137595n0 = new ValueValidator() { // from class: com.yandex.div2.q0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainer.m125122F(((Double) obj).doubleValue());
            }
        };
        f137596o0 = new ValueValidator() { // from class: com.yandex.div2.r0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainer.m125123G(((Long) obj).longValue());
            }
        };
        f137597p0 = new ValueValidator() { // from class: com.yandex.div2.s0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainer.m125124H(((Long) obj).longValue());
            }
        };
        f137598q0 = new ListValidator() { // from class: com.yandex.div2.t0
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivContainer.m125125I(list);
            }
        };
        f137599r0 = new Function2<ParsingEnvironment, JSONObject, DivContainer>() { // from class: com.yandex.div2.DivContainer$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivContainer invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivContainer.INSTANCE.m125151a(env, it);
            }
        };
    }

    public DivContainer(DivAccessibility divAccessibility, DivAction divAction, DivAnimation actionAnimation, List list, Expression expression, Expression expression2, Expression alpha, DivAspect divAspect, List list2, DivBorder divBorder, Expression clipToBounds, Expression expression3, Expression contentAlignmentHorizontal, Expression contentAlignmentVertical, List list3, List list4, List list5, DivFocus divFocus, DivSize height, String str, DivCollectionItemBuilder divCollectionItemBuilder, List list6, Expression layoutMode, DivLayoutProvider divLayoutProvider, Separator separator, List list7, DivEdgeInsets divEdgeInsets, Expression orientation, DivEdgeInsets divEdgeInsets2, Expression expression4, Expression expression5, List list8, Separator separator2, List list9, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list10, List list11, List list12, Expression visibility, DivVisibilityAction divVisibilityAction, List list13, DivSize width) {
        Intrinsics.m151744j(actionAnimation, "actionAnimation");
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(clipToBounds, "clipToBounds");
        Intrinsics.m151744j(contentAlignmentHorizontal, "contentAlignmentHorizontal");
        Intrinsics.m151744j(contentAlignmentVertical, "contentAlignmentVertical");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(layoutMode, "layoutMode");
        Intrinsics.m151744j(orientation, "orientation");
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
        this.clipToBounds = clipToBounds;
        this.columnSpan = expression3;
        this.contentAlignmentHorizontal = contentAlignmentHorizontal;
        this.contentAlignmentVertical = contentAlignmentVertical;
        this.disappearActions = list3;
        this.doubletapActions = list4;
        this.extensions = list5;
        this.focus = divFocus;
        this.height = height;
        this.id = str;
        this.itemBuilder = divCollectionItemBuilder;
        this.items = list6;
        this.layoutMode = layoutMode;
        this.layoutProvider = divLayoutProvider;
        this.lineSeparator = separator;
        this.longtapActions = list7;
        this.margins = divEdgeInsets;
        this.orientation = orientation;
        this.paddings = divEdgeInsets2;
        this.reuseId = expression4;
        this.rowSpan = expression5;
        this.selectedActions = list8;
        this.separator = separator2;
        this.tooltips = list9;
        this.transform = divTransform;
        this.transitionChange = divChangeTransition;
        this.transitionIn = divAppearanceTransition;
        this.transitionOut = divAppearanceTransition2;
        this.transitionTriggers = list10;
        this.variableTriggers = list11;
        this.variables = list12;
        this.visibility = visibility;
        this.visibilityAction = divVisibilityAction;
        this.visibilityActions = list13;
        this.width = width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final boolean m125122F(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final boolean m125123G(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m125124H(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final boolean m125125I(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: renamed from: f0 */
    public static /* synthetic */ DivContainer m125147f0(DivContainer divContainer, DivAccessibility divAccessibility, DivAction divAction, DivAnimation divAnimation, List list, Expression expression, Expression expression2, Expression expression3, DivAspect divAspect, List list2, DivBorder divBorder, Expression expression4, Expression expression5, Expression expression6, Expression expression7, List list3, List list4, List list5, DivFocus divFocus, DivSize divSize, String str, DivCollectionItemBuilder divCollectionItemBuilder, List list6, Expression expression8, DivLayoutProvider divLayoutProvider, Separator separator, List list7, DivEdgeInsets divEdgeInsets, Expression expression9, DivEdgeInsets divEdgeInsets2, Expression expression10, Expression expression11, List list8, Separator separator2, List list9, DivTransform divTransform, DivChangeTransition divChangeTransition, DivAppearanceTransition divAppearanceTransition, DivAppearanceTransition divAppearanceTransition2, List list10, List list11, List list12, Expression expression12, DivVisibilityAction divVisibilityAction, List list13, DivSize divSize2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        DivAccessibility accessibility = (i3 & 1) != 0 ? divContainer.getAccessibility() : divAccessibility;
        DivAction divAction2 = (i3 & 2) != 0 ? divContainer.action : divAction;
        DivAnimation divAnimation2 = (i3 & 4) != 0 ? divContainer.actionAnimation : divAnimation;
        List list14 = (i3 & 8) != 0 ? divContainer.actions : list;
        Expression alignmentHorizontal = (i3 & 16) != 0 ? divContainer.getAlignmentHorizontal() : expression;
        Expression alignmentVertical = (i3 & 32) != 0 ? divContainer.getAlignmentVertical() : expression2;
        Expression alpha = (i3 & 64) != 0 ? divContainer.getAlpha() : expression3;
        DivAspect divAspect2 = (i3 & 128) != 0 ? divContainer.aspect : divAspect;
        List background = (i3 & 256) != 0 ? divContainer.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : list2;
        DivBorder border = (i3 & 512) != 0 ? divContainer.getBorder() : divBorder;
        Expression expression13 = (i3 & 1024) != 0 ? divContainer.clipToBounds : expression4;
        Expression columnSpan = (i3 & C13781a.f101803n) != 0 ? divContainer.getColumnSpan() : expression5;
        Expression expression14 = (i3 & 4096) != 0 ? divContainer.contentAlignmentHorizontal : expression6;
        Expression expression15 = (i3 & Segment.SIZE) != 0 ? divContainer.contentAlignmentVertical : expression7;
        List disappearActions = (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? divContainer.getDisappearActions() : list3;
        List list15 = (i3 & 32768) != 0 ? divContainer.doubletapActions : list4;
        List extensions = (i3 & 65536) != 0 ? divContainer.getExtensions() : list5;
        DivFocus focus = (i3 & 131072) != 0 ? divContainer.getFocus() : divFocus;
        DivSize height = (i3 & 262144) != 0 ? divContainer.getHeight() : divSize;
        String id = (i3 & 524288) != 0 ? divContainer.getId() : str;
        List list16 = list15;
        DivCollectionItemBuilder divCollectionItemBuilder2 = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? divContainer.itemBuilder : divCollectionItemBuilder;
        List list17 = (i3 & 2097152) != 0 ? divContainer.items : list6;
        Expression expression16 = (i3 & 4194304) != 0 ? divContainer.layoutMode : expression8;
        return divContainer.m125148e0(accessibility, divAction2, divAnimation2, list14, alignmentHorizontal, alignmentVertical, alpha, divAspect2, background, border, expression13, columnSpan, expression14, expression15, disappearActions, list16, extensions, focus, height, id, divCollectionItemBuilder2, list17, expression16, (i3 & 8388608) != 0 ? divContainer.getLayoutProvider() : divLayoutProvider, (i3 & 16777216) != 0 ? divContainer.lineSeparator : separator, (i3 & 33554432) != 0 ? divContainer.longtapActions : list7, (i3 & 67108864) != 0 ? divContainer.getMargins() : divEdgeInsets, (i3 & 134217728) != 0 ? divContainer.orientation : expression9, (i3 & DriveFile.MODE_READ_ONLY) != 0 ? divContainer.getPaddings() : divEdgeInsets2, (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? divContainer.getReuseId() : expression10, (i3 & 1073741824) != 0 ? divContainer.getRowSpan() : expression11, (i3 & Integer.MIN_VALUE) != 0 ? divContainer.getSelectedActions() : list8, (i4 & 1) != 0 ? divContainer.separator : separator2, (i4 & 2) != 0 ? divContainer.getTooltips() : list9, (i4 & 4) != 0 ? divContainer.getTransform() : divTransform, (i4 & 8) != 0 ? divContainer.getTransitionChange() : divChangeTransition, (i4 & 16) != 0 ? divContainer.getTransitionIn() : divAppearanceTransition, (i4 & 32) != 0 ? divContainer.getTransitionOut() : divAppearanceTransition2, (i4 & 64) != 0 ? divContainer.getTransitionTriggers() : list10, (i4 & 128) != 0 ? divContainer.getVariableTriggers() : list11, (i4 & 256) != 0 ? divContainer.getVariables() : list12, (i4 & 512) != 0 ? divContainer.getVisibility() : expression12, (i4 & 1024) != 0 ? divContainer.getVisibilityAction() : divVisibilityAction, (i4 & C13781a.f101803n) != 0 ? divContainer.getVisibilityActions() : list13, (i4 & 4096) != 0 ? divContainer.getWidth() : divSize2);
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
        int iM125150h0 = m125150h0();
        List list = this.items;
        int iMo122799c = 0;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iMo122799c += ((Div) it.next()).mo122799c();
            }
        }
        int i3 = iM125150h0 + iMo122799c;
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

    /* JADX INFO: renamed from: e0 */
    public DivContainer m125148e0(DivAccessibility accessibility, DivAction action, DivAnimation actionAnimation, List actions, Expression alignmentHorizontal, Expression alignmentVertical, Expression alpha, DivAspect aspect, List background, DivBorder border, Expression clipToBounds, Expression columnSpan, Expression contentAlignmentHorizontal, Expression contentAlignmentVertical, List disappearActions, List doubletapActions, List extensions, DivFocus focus, DivSize height, String id, DivCollectionItemBuilder itemBuilder, List items, Expression layoutMode, DivLayoutProvider layoutProvider, Separator lineSeparator, List longtapActions, DivEdgeInsets margins, Expression orientation, DivEdgeInsets paddings, Expression reuseId, Expression rowSpan, List selectedActions, Separator separator, List tooltips, DivTransform transform, DivChangeTransition transitionChange, DivAppearanceTransition transitionIn, DivAppearanceTransition transitionOut, List transitionTriggers, List variableTriggers, List variables, Expression visibility, DivVisibilityAction visibilityAction, List visibilityActions, DivSize width) {
        Intrinsics.m151744j(actionAnimation, "actionAnimation");
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(clipToBounds, "clipToBounds");
        Intrinsics.m151744j(contentAlignmentHorizontal, "contentAlignmentHorizontal");
        Intrinsics.m151744j(contentAlignmentVertical, "contentAlignmentVertical");
        Intrinsics.m151744j(height, "height");
        Intrinsics.m151744j(layoutMode, "layoutMode");
        Intrinsics.m151744j(orientation, "orientation");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(width, "width");
        return new DivContainer(accessibility, action, actionAnimation, actions, alignmentHorizontal, alignmentVertical, alpha, aspect, background, border, clipToBounds, columnSpan, contentAlignmentHorizontal, contentAlignmentVertical, disappearActions, doubletapActions, extensions, focus, height, id, itemBuilder, items, layoutMode, layoutProvider, lineSeparator, longtapActions, margins, orientation, paddings, reuseId, rowSpan, selectedActions, separator, tooltips, transform, transitionChange, transitionIn, transitionOut, transitionTriggers, variableTriggers, variables, visibility, visibilityAction, visibilityActions, width);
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

    /* JADX INFO: renamed from: g0, reason: from getter */
    public List getVariableTriggers() {
        return this.variableTriggers;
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

    /* JADX INFO: renamed from: h0 */
    public int m125150h0() {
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
        Integer num = this._propertiesHash;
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
        int iMo122799c15 = i4 + (border != null ? border.mo122799c() : 0) + this.clipToBounds.hashCode();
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
        int iMo122799c16 = i7 + (focus != null ? focus.mo122799c() : 0) + getHeight().mo122799c();
        String id = getId();
        int iHashCode5 = iMo122799c16 + (id != null ? id.hashCode() : 0);
        DivCollectionItemBuilder divCollectionItemBuilder = this.itemBuilder;
        int iMo122799c17 = iHashCode5 + (divCollectionItemBuilder != null ? divCollectionItemBuilder.mo122799c() : 0) + this.layoutMode.hashCode();
        DivLayoutProvider layoutProvider = getLayoutProvider();
        int iMo122799c18 = iMo122799c17 + (layoutProvider != null ? layoutProvider.mo122799c() : 0);
        Separator separator = this.lineSeparator;
        int iMo122799c19 = iMo122799c18 + (separator != null ? separator.mo122799c() : 0);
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
        int i8 = iMo122799c19 + iMo122799c6;
        DivEdgeInsets margins = getMargins();
        int iMo122799c20 = i8 + (margins != null ? margins.mo122799c() : 0) + this.orientation.hashCode();
        DivEdgeInsets paddings = getPaddings();
        int iMo122799c21 = iMo122799c20 + (paddings != null ? paddings.mo122799c() : 0);
        Expression reuseId = getReuseId();
        int iHashCode6 = iMo122799c21 + (reuseId != null ? reuseId.hashCode() : 0);
        Expression rowSpan = getRowSpan();
        int iHashCode7 = iHashCode6 + (rowSpan != null ? rowSpan.hashCode() : 0);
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
        int i9 = iHashCode7 + iMo122799c7;
        Separator separator2 = this.separator;
        int iMo122799c22 = i9 + (separator2 != null ? separator2.mo122799c() : 0);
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
        int i10 = iMo122799c22 + iMo122799c8;
        DivTransform transform = getTransform();
        int iMo122799c23 = i10 + (transform != null ? transform.mo122799c() : 0);
        DivChangeTransition transitionChange = getTransitionChange();
        int iMo122799c24 = iMo122799c23 + (transitionChange != null ? transitionChange.mo122799c() : 0);
        DivAppearanceTransition transitionIn = getTransitionIn();
        int iMo122799c25 = iMo122799c24 + (transitionIn != null ? transitionIn.mo122799c() : 0);
        DivAppearanceTransition transitionOut = getTransitionOut();
        int iMo122799c26 = iMo122799c25 + (transitionOut != null ? transitionOut.mo122799c() : 0);
        List transitionTriggers = getTransitionTriggers();
        int iHashCode8 = iMo122799c26 + (transitionTriggers != null ? transitionTriggers.hashCode() : 0);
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
        int i11 = iHashCode8 + iMo122799c9;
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
        int iHashCode9 = i11 + iMo122799c10 + getVisibility().hashCode();
        DivVisibilityAction visibilityAction = getVisibilityAction();
        int iMo122799c27 = iHashCode9 + (visibilityAction != null ? visibilityAction.mo122799c() : 0);
        List visibilityActions = getVisibilityActions();
        if (visibilityActions != null) {
            Iterator it11 = visibilityActions.iterator();
            while (it11.hasNext()) {
                iMo122799c11 += ((DivVisibilityAction) it11.next()).mo122799c();
            }
        }
        int iMo122799c28 = iMo122799c27 + iMo122799c11 + getWidth().mo122799c();
        this._propertiesHash = Integer.valueOf(iMo122799c28);
        return iMo122799c28;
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
        JsonParserKt.m123403j(jSONObject, "alignment_horizontal", getAlignmentHorizontal(), new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivContainer$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "alignment_vertical", getAlignmentVertical(), new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivContainer$writeToJSON$2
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
        JsonParserKt.m123402i(jSONObject, "clip_to_bounds", this.clipToBounds);
        JsonParserKt.m123402i(jSONObject, "column_span", getColumnSpan());
        JsonParserKt.m123403j(jSONObject, "content_alignment_horizontal", this.contentAlignmentHorizontal, new Function1<DivContentAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivContainer$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivContentAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivContentAlignmentHorizontal.INSTANCE.m125303b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "content_alignment_vertical", this.contentAlignmentVertical, new Function1<DivContentAlignmentVertical, String>() { // from class: com.yandex.div2.DivContainer$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivContentAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivContentAlignmentVertical.INSTANCE.m125309b(v2);
            }
        });
        JsonParserKt.m123399f(jSONObject, "disappear_actions", getDisappearActions());
        JsonParserKt.m123399f(jSONObject, "doubletap_actions", this.doubletapActions);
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
        DivCollectionItemBuilder divCollectionItemBuilder = this.itemBuilder;
        if (divCollectionItemBuilder != null) {
            jSONObject.put("item_builder", divCollectionItemBuilder.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "items", this.items);
        JsonParserKt.m123403j(jSONObject, "layout_mode", this.layoutMode, new Function1<LayoutMode, String>() { // from class: com.yandex.div2.DivContainer$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivContainer.LayoutMode v2) {
                Intrinsics.m151744j(v2, "v");
                return DivContainer.LayoutMode.INSTANCE.m125164b(v2);
            }
        });
        DivLayoutProvider layoutProvider = getLayoutProvider();
        if (layoutProvider != null) {
            jSONObject.put("layout_provider", layoutProvider.mo124139u());
        }
        Separator separator = this.lineSeparator;
        if (separator != null) {
            jSONObject.put("line_separator", separator.mo124139u());
        }
        JsonParserKt.m123399f(jSONObject, "longtap_actions", this.longtapActions);
        DivEdgeInsets margins = getMargins();
        if (margins != null) {
            jSONObject.put("margins", margins.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, "orientation", this.orientation, new Function1<Orientation, String>() { // from class: com.yandex.div2.DivContainer$writeToJSON$6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivContainer.Orientation v2) {
                Intrinsics.m151744j(v2, "v");
                return DivContainer.Orientation.INSTANCE.m125170b(v2);
            }
        });
        DivEdgeInsets paddings = getPaddings();
        if (paddings != null) {
            jSONObject.put("paddings", paddings.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "reuse_id", getReuseId());
        JsonParserKt.m123402i(jSONObject, "row_span", getRowSpan());
        JsonParserKt.m123399f(jSONObject, "selected_actions", getSelectedActions());
        Separator separator2 = this.separator;
        if (separator2 != null) {
            jSONObject.put("separator", separator2.mo124139u());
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
        JsonParserKt.m123400g(jSONObject, "transition_triggers", getTransitionTriggers(), new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivContainer$writeToJSON$7
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "container", null, 4, null);
        JsonParserKt.m123399f(jSONObject, "variable_triggers", getVariableTriggers());
        JsonParserKt.m123399f(jSONObject, "variables", getVariables());
        JsonParserKt.m123403j(jSONObject, "visibility", getVisibility(), new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivContainer$writeToJSON$8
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
