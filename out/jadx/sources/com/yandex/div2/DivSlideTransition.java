package com.yandex.div2;

import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.data.Hashable;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelper;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.internal.parser.ValueValidator;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002$%BU\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00108\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, m150671d2 = {"Lcom/yandex/div2/DivSlideTransition;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivTransitionBase;", "Lcom/yandex/div2/DivDimension;", "distance", "Lcom/yandex/div/json/expressions/Expression;", "", IronSourceConstants.EVENTS_DURATION, "Lcom/yandex/div2/DivSlideTransition$Edge;", "edge", "Lcom/yandex/div2/DivAnimationInterpolator;", "interpolator", "startDelay", "<init>", "(Lcom/yandex/div2/DivDimension;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div2/DivDimension;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", C13832nb.f102296q, "()Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "o", "e", TtmlNode.TAG_P, "f", "Ljava/lang/Integer;", "_hash", "g", "Companion", "Edge", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivSlideTransition implements JSONSerializable, Hashable, DivTransitionBase {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    private static final Expression f141944h;

    /* JADX INFO: renamed from: i */
    private static final Expression f141945i;

    /* JADX INFO: renamed from: j */
    private static final Expression f141946j;

    /* JADX INFO: renamed from: k */
    private static final Expression f141947k;

    /* JADX INFO: renamed from: l */
    private static final TypeHelper f141948l;

    /* JADX INFO: renamed from: m */
    private static final TypeHelper f141949m;

    /* JADX INFO: renamed from: n */
    private static final ValueValidator f141950n;

    /* JADX INFO: renamed from: o */
    private static final ValueValidator f141951o;

    /* JADX INFO: renamed from: p */
    private static final Function2 f141952p;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DivDimension distance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Expression duration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Expression edge;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Expression interpolator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Expression startDelay;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivSlideTransition$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivSlideTransition;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSlideTransition;", "Lcom/yandex/div/json/expressions/Expression;", "", "DURATION_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "DURATION_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "Lcom/yandex/div2/DivSlideTransition$Edge;", "EDGE_DEFAULT_VALUE", "Lcom/yandex/div2/DivAnimationInterpolator;", "INTERPOLATOR_DEFAULT_VALUE", "START_DELAY_DEFAULT_VALUE", "START_DELAY_VALIDATOR", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_EDGE", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_INTERPOLATOR", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivSlideTransition m128137a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivDimension divDimension = (DivDimension) JsonParser.m123345C(json, "distance", DivDimension.INSTANCE.m125529b(), logger, env);
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivSlideTransition.f141950n;
            Expression expression = DivSlideTransition.f141944h;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Expression expressionM123354L = JsonParser.m123354L(json, IronSourceConstants.EVENTS_DURATION, function1M123466d, valueValidator, logger, env, expression, typeHelper);
            if (expressionM123354L == null) {
                expressionM123354L = DivSlideTransition.f141944h;
            }
            Expression expression2 = expressionM123354L;
            Expression expressionM123356N = JsonParser.m123356N(json, "edge", Edge.INSTANCE.m128144a(), logger, env, DivSlideTransition.f141945i, DivSlideTransition.f141948l);
            if (expressionM123356N == null) {
                expressionM123356N = DivSlideTransition.f141945i;
            }
            Expression expression3 = expressionM123356N;
            Expression expressionM123356N2 = JsonParser.m123356N(json, "interpolator", DivAnimationInterpolator.INSTANCE.m124827a(), logger, env, DivSlideTransition.f141946j, DivSlideTransition.f141949m);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivSlideTransition.f141946j;
            }
            Expression expression4 = expressionM123356N2;
            Expression expressionM123354L2 = JsonParser.m123354L(json, "start_delay", ParsingConvertersKt.m123466d(), DivSlideTransition.f141951o, logger, env, DivSlideTransition.f141947k, typeHelper);
            if (expressionM123354L2 == null) {
                expressionM123354L2 = DivSlideTransition.f141947k;
            }
            return new DivSlideTransition(divDimension, expression2, expression3, expression4, expressionM123354L2);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivSlideTransition$Edge;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Converter", "f", "g", "h", "i", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum Edge {
        LEFT(TtmlNode.LEFT),
        TOP("top"),
        RIGHT(TtmlNode.RIGHT),
        BOTTOM("bottom");


        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        private static final Function1 f141963d = new Function1<String, Edge>() { // from class: com.yandex.div2.DivSlideTransition$Edge$Converter$FROM_STRING$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSlideTransition.Edge invoke(String string) {
                Intrinsics.m151744j(string, "string");
                DivSlideTransition.Edge edge = DivSlideTransition.Edge.LEFT;
                if (Intrinsics.m151739e(string, edge.value)) {
                    return edge;
                }
                DivSlideTransition.Edge edge2 = DivSlideTransition.Edge.TOP;
                if (Intrinsics.m151739e(string, edge2.value)) {
                    return edge2;
                }
                DivSlideTransition.Edge edge3 = DivSlideTransition.Edge.RIGHT;
                if (Intrinsics.m151739e(string, edge3.value)) {
                    return edge3;
                }
                DivSlideTransition.Edge edge4 = DivSlideTransition.Edge.BOTTOM;
                if (Intrinsics.m151739e(string, edge4.value)) {
                    return edge4;
                }
                return null;
            }
        };

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String value;

        /* JADX INFO: renamed from: com.yandex.div2.DivSlideTransition$Edge$Converter, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivSlideTransition$Edge$Converter;", "", "<init>", "()V", "Lcom/yandex/div2/DivSlideTransition$Edge;", "obj", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivSlideTransition$Edge;)Ljava/lang/String;", "Lkotlin/Function1;", "FROM_STRING", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function1 m128144a() {
                return Edge.f141963d;
            }

            /* JADX INFO: renamed from: b */
            public final String m128145b(Edge obj) {
                Intrinsics.m151744j(obj, "obj");
                return obj.value;
            }
        }

        Edge(String str) {
            this.value = str;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f141944h = companion.m124188a(200L);
        f141945i = companion.m124188a(Edge.BOTTOM);
        f141946j = companion.m124188a(DivAnimationInterpolator.EASE_IN_OUT);
        f141947k = companion.m124188a(0L);
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f141948l = companion2.m123481a(ArraysKt.m150994p0(Edge.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSlideTransition$Companion$TYPE_HELPER_EDGE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivSlideTransition.Edge);
            }
        });
        f141949m = companion2.m123481a(ArraysKt.m150994p0(DivAnimationInterpolator.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSlideTransition$Companion$TYPE_HELPER_INTERPOLATOR$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAnimationInterpolator);
            }
        });
        f141950n = new ValueValidator() { // from class: com.yandex.div2.tc
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSlideTransition.m128124d(((Long) obj).longValue());
            }
        };
        f141951o = new ValueValidator() { // from class: com.yandex.div2.uc
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSlideTransition.m128125e(((Long) obj).longValue());
            }
        };
        f141952p = new Function2<ParsingEnvironment, JSONObject, DivSlideTransition>() { // from class: com.yandex.div2.DivSlideTransition$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSlideTransition invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivSlideTransition.INSTANCE.m128137a(env, it);
            }
        };
    }

    public DivSlideTransition(DivDimension divDimension, Expression duration, Expression edge, Expression interpolator, Expression startDelay) {
        Intrinsics.m151744j(duration, "duration");
        Intrinsics.m151744j(edge, "edge");
        Intrinsics.m151744j(interpolator, "interpolator");
        Intrinsics.m151744j(startDelay, "startDelay");
        this.distance = divDimension;
        this.duration = duration;
        this.edge = edge;
        this.interpolator = interpolator;
        this.startDelay = startDelay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m128124d(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m128125e(long j3) {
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
        DivDimension divDimension = this.distance;
        int iMo122799c = iHashCode + (divDimension != null ? divDimension.mo122799c() : 0) + getDuration().hashCode() + this.edge.hashCode() + getInterpolator().hashCode() + getStartDelay().hashCode();
        this._hash = Integer.valueOf(iMo122799c);
        return iMo122799c;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public Expression getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public Expression getInterpolator() {
        return this.interpolator;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public Expression getStartDelay() {
        return this.startDelay;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        DivDimension divDimension = this.distance;
        if (divDimension != null) {
            jSONObject.put("distance", divDimension.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, IronSourceConstants.EVENTS_DURATION, getDuration());
        JsonParserKt.m123403j(jSONObject, "edge", this.edge, new Function1<Edge, String>() { // from class: com.yandex.div2.DivSlideTransition$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivSlideTransition.Edge v2) {
                Intrinsics.m151744j(v2, "v");
                return DivSlideTransition.Edge.INSTANCE.m128145b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "interpolator", getInterpolator(), new Function1<DivAnimationInterpolator, String>() { // from class: com.yandex.div2.DivSlideTransition$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAnimationInterpolator v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAnimationInterpolator.INSTANCE.m124828b(v2);
            }
        });
        JsonParserKt.m123402i(jSONObject, "start_delay", getStartDelay());
        JsonParserKt.m123401h(jSONObject, "type", "slide", null, 4, null);
        return jSONObject;
    }
}
