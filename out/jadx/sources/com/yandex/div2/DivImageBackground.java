package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001'By\b\u0007\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0018\u0010%\u001a\u0004\u0018\u00010\u00158\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, m150671d2 = {"Lcom/yandex/div2/DivImageBackground;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", "alpha", "Lcom/yandex/div2/DivAlignmentHorizontal;", "contentAlignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "contentAlignmentVertical", "", "Lcom/yandex/div2/DivFilter;", "filters", "Landroid/net/Uri;", "imageUrl", "", "preloadRequired", "Lcom/yandex/div2/DivImageScale;", "scale", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "e", "f", "g", "h", "Ljava/lang/Integer;", "_hash", "i", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivImageBackground implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    private static final Expression f139523j;

    /* JADX INFO: renamed from: k */
    private static final Expression f139524k;

    /* JADX INFO: renamed from: l */
    private static final Expression f139525l;

    /* JADX INFO: renamed from: m */
    private static final Expression f139526m;

    /* JADX INFO: renamed from: n */
    private static final Expression f139527n;

    /* JADX INFO: renamed from: o */
    private static final TypeHelper f139528o;

    /* JADX INFO: renamed from: p */
    private static final TypeHelper f139529p;

    /* JADX INFO: renamed from: q */
    private static final TypeHelper f139530q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f139531r;

    /* JADX INFO: renamed from: s */
    private static final Function2 f139532s;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Expression alpha;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Expression contentAlignmentHorizontal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Expression contentAlignmentVertical;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List filters;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Expression imageUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Expression preloadRequired;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Expression scale;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006\""}, m150671d2 = {"Lcom/yandex/div2/DivImageBackground$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivImageBackground;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivImageBackground;", "Lcom/yandex/div/json/expressions/Expression;", "", "ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "CONTENT_ALIGNMENT_HORIZONTAL_DEFAULT_VALUE", "Lcom/yandex/div2/DivAlignmentVertical;", "CONTENT_ALIGNMENT_VERTICAL_DEFAULT_VALUE", "", "PRELOAD_REQUIRED_DEFAULT_VALUE", "Lcom/yandex/div2/DivImageScale;", "SCALE_DEFAULT_VALUE", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_CONTENT_ALIGNMENT_HORIZONTAL", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_CONTENT_ALIGNMENT_VERTICAL", "TYPE_HELPER_SCALE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivImageBackground m126450a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Expression expressionM123354L = JsonParser.m123354L(json, "alpha", ParsingConvertersKt.m123465c(), DivImageBackground.f139531r, logger, env, DivImageBackground.f139523j, TypeHelpersKt.f135654d);
            if (expressionM123354L == null) {
                expressionM123354L = DivImageBackground.f139523j;
            }
            Expression expression = expressionM123354L;
            Expression expressionM123356N = JsonParser.m123356N(json, "content_alignment_horizontal", DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, DivImageBackground.f139524k, DivImageBackground.f139528o);
            if (expressionM123356N == null) {
                expressionM123356N = DivImageBackground.f139524k;
            }
            Expression expression2 = expressionM123356N;
            Expression expressionM123356N2 = JsonParser.m123356N(json, "content_alignment_vertical", DivAlignmentVertical.INSTANCE.m124794a(), logger, env, DivImageBackground.f139525l, DivImageBackground.f139529p);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivImageBackground.f139525l;
            }
            Expression expression3 = expressionM123356N2;
            List listM123362T = JsonParser.m123362T(json, "filters", DivFilter.INSTANCE.m125768b(), logger, env);
            Expression expressionM123385w = JsonParser.m123385w(json, CampaignEx.JSON_KEY_IMAGE_URL, ParsingConvertersKt.m123468f(), logger, env, TypeHelpersKt.f135655e);
            Intrinsics.m151743i(expressionM123385w, "readExpression(json, \"im…er, env, TYPE_HELPER_URI)");
            Expression expressionM123356N3 = JsonParser.m123356N(json, "preload_required", ParsingConvertersKt.m123463a(), logger, env, DivImageBackground.f139526m, TypeHelpersKt.f135651a);
            if (expressionM123356N3 == null) {
                expressionM123356N3 = DivImageBackground.f139526m;
            }
            Expression expression4 = expressionM123356N3;
            Expression expressionM123356N4 = JsonParser.m123356N(json, "scale", DivImageScale.INSTANCE.m126490a(), logger, env, DivImageBackground.f139527n, DivImageBackground.f139530q);
            if (expressionM123356N4 == null) {
                expressionM123356N4 = DivImageBackground.f139527n;
            }
            return new DivImageBackground(expression, expression2, expression3, listM123362T, expressionM123385w, expression4, expressionM123356N4);
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f139523j = companion.m124188a(Double.valueOf(1.0d));
        f139524k = companion.m124188a(DivAlignmentHorizontal.CENTER);
        f139525l = companion.m124188a(DivAlignmentVertical.CENTER);
        f139526m = companion.m124188a(Boolean.FALSE);
        f139527n = companion.m124188a(DivImageScale.FILL);
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f139528o = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageBackground$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f139529p = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageBackground$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f139530q = companion2.m123481a(ArraysKt.m150994p0(DivImageScale.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageBackground$Companion$TYPE_HELPER_SCALE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivImageScale);
            }
        });
        f139531r = new ValueValidator() { // from class: com.yandex.div2.f6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivImageBackground.m126440b(((Double) obj).doubleValue());
            }
        };
        f139532s = new Function2<ParsingEnvironment, JSONObject, DivImageBackground>() { // from class: com.yandex.div2.DivImageBackground$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivImageBackground invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivImageBackground.INSTANCE.m126450a(env, it);
            }
        };
    }

    public DivImageBackground(Expression alpha, Expression contentAlignmentHorizontal, Expression contentAlignmentVertical, List list, Expression imageUrl, Expression preloadRequired, Expression scale) {
        Intrinsics.m151744j(alpha, "alpha");
        Intrinsics.m151744j(contentAlignmentHorizontal, "contentAlignmentHorizontal");
        Intrinsics.m151744j(contentAlignmentVertical, "contentAlignmentVertical");
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(preloadRequired, "preloadRequired");
        Intrinsics.m151744j(scale, "scale");
        this.alpha = alpha;
        this.contentAlignmentHorizontal = contentAlignmentHorizontal;
        this.contentAlignmentVertical = contentAlignmentVertical;
        this.filters = list;
        this.imageUrl = imageUrl;
        this.preloadRequired = preloadRequired;
        this.scale = scale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final boolean m126440b(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.alpha.hashCode() + this.contentAlignmentHorizontal.hashCode() + this.contentAlignmentVertical.hashCode();
        List list = this.filters;
        int iMo122799c = 0;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iMo122799c += ((DivFilter) it.next()).mo122799c();
            }
        }
        int iHashCode2 = iHashCode + iMo122799c + this.imageUrl.hashCode() + this.preloadRequired.hashCode() + this.scale.hashCode();
        this._hash = Integer.valueOf(iHashCode2);
        return iHashCode2;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonParserKt.m123402i(jSONObject, "alpha", this.alpha);
        JsonParserKt.m123403j(jSONObject, "content_alignment_horizontal", this.contentAlignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivImageBackground$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonParserKt.m123403j(jSONObject, "content_alignment_vertical", this.contentAlignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivImageBackground$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonParserKt.m123399f(jSONObject, "filters", this.filters);
        JsonParserKt.m123403j(jSONObject, CampaignEx.JSON_KEY_IMAGE_URL, this.imageUrl, ParsingConvertersKt.m123469g());
        JsonParserKt.m123402i(jSONObject, "preload_required", this.preloadRequired);
        JsonParserKt.m123403j(jSONObject, "scale", this.scale, new Function1<DivImageScale, String>() { // from class: com.yandex.div2.DivImageBackground$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivImageScale v2) {
                Intrinsics.m151744j(v2, "v");
                return DivImageScale.INSTANCE.m126491b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "image", null, 4, null);
        return jSONObject;
    }
}
