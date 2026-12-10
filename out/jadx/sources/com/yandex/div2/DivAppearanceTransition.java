package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.Hashable;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingExceptionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u00012\u00020\u0002:\u0005\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0001\u0004\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div2/DivAppearanceTransition;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "<init>", "()V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Ljava/lang/Integer;", "_hash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "Fade", "Scale", "Set", "Slide", "Lcom/yandex/div2/DivAppearanceTransition$Fade;", "Lcom/yandex/div2/DivAppearanceTransition$Scale;", "Lcom/yandex/div2/DivAppearanceTransition$Set;", "Lcom/yandex/div2/DivAppearanceTransition$Slide;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivAppearanceTransition implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final Function2 f137338c = new Function2<ParsingEnvironment, JSONObject, DivAppearanceTransition>() { // from class: com.yandex.div2.DivAppearanceTransition$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivAppearanceTransition invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return DivAppearanceTransition.INSTANCE.m124878a(env, it);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivAppearanceTransition$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivAppearanceTransition;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivAppearanceTransition;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: a */
        public final DivAppearanceTransition m124878a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            String str = (String) JsonParserKt.m123395b(json, "type", null, env.getLogger(), env, 2, null);
            switch (str.hashCode()) {
                case 113762:
                    if (str.equals("set")) {
                        return new Set(DivAppearanceSetTransition.INSTANCE.m124866a(env, json));
                    }
                    break;
                case 3135100:
                    if (str.equals("fade")) {
                        return new Fade(DivFadeTransition.INSTANCE.m125729a(env, json));
                    }
                    break;
                case 109250890:
                    if (str.equals("scale")) {
                        return new Scale(DivScaleTransition.INSTANCE.m127682a(env, json));
                    }
                    break;
                case 109526449:
                    if (str.equals("slide")) {
                        return new Slide(DivSlideTransition.INSTANCE.m128137a(env, json));
                    }
                    break;
            }
            JsonTemplate jsonTemplateMo124141a = env.getTemplates().mo124141a(str, json);
            DivAppearanceTransitionTemplate divAppearanceTransitionTemplate = jsonTemplateMo124141a instanceof DivAppearanceTransitionTemplate ? (DivAppearanceTransitionTemplate) jsonTemplateMo124141a : null;
            if (divAppearanceTransitionTemplate != null) {
                return divAppearanceTransitionTemplate.mo124140a(env, json);
            }
            throw ParsingExceptionKt.m124167w(json, "type", str);
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m124879b() {
            return DivAppearanceTransition.f137338c;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivAppearanceTransition$Fade;", "Lcom/yandex/div2/DivAppearanceTransition;", "Lcom/yandex/div2/DivFadeTransition;", "value", "<init>", "(Lcom/yandex/div2/DivFadeTransition;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivFadeTransition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivFadeTransition;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Fade extends DivAppearanceTransition {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final DivFadeTransition value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fade(DivFadeTransition value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public DivFadeTransition getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivAppearanceTransition$Scale;", "Lcom/yandex/div2/DivAppearanceTransition;", "Lcom/yandex/div2/DivScaleTransition;", "value", "<init>", "(Lcom/yandex/div2/DivScaleTransition;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivScaleTransition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivScaleTransition;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Scale extends DivAppearanceTransition {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final DivScaleTransition value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Scale(DivScaleTransition value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public DivScaleTransition getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivAppearanceTransition$Set;", "Lcom/yandex/div2/DivAppearanceTransition;", "Lcom/yandex/div2/DivAppearanceSetTransition;", "value", "<init>", "(Lcom/yandex/div2/DivAppearanceSetTransition;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivAppearanceSetTransition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivAppearanceSetTransition;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Set extends DivAppearanceTransition {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final DivAppearanceSetTransition value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Set(DivAppearanceSetTransition value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public DivAppearanceSetTransition getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivAppearanceTransition$Slide;", "Lcom/yandex/div2/DivAppearanceTransition;", "Lcom/yandex/div2/DivSlideTransition;", "value", "<init>", "(Lcom/yandex/div2/DivSlideTransition;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivSlideTransition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivSlideTransition;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Slide extends DivAppearanceTransition {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final DivSlideTransition value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Slide(DivSlideTransition value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public DivSlideTransition getValue() {
            return this.value;
        }
    }

    private DivAppearanceTransition() {
    }

    public /* synthetic */ DivAppearanceTransition(DefaultConstructorMarker defaultConstructorMarker) {
        this();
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
        if (this instanceof Set) {
            iMo122799c = ((Set) this).getValue().mo122799c();
        } else if (this instanceof Fade) {
            iMo122799c = ((Fade) this).getValue().mo122799c();
        } else if (this instanceof Scale) {
            iMo122799c = ((Scale) this).getValue().mo122799c();
        } else {
            if (!(this instanceof Slide)) {
                throw new NoWhenBranchMatchedException();
            }
            iMo122799c = ((Slide) this).getValue().mo122799c();
        }
        int i3 = iHashCode + iMo122799c;
        this._hash = Integer.valueOf(i3);
        return i3;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() {
        if (this instanceof Set) {
            return ((Set) this).getValue().mo124139u();
        }
        if (this instanceof Fade) {
            return ((Fade) this).getValue().mo124139u();
        }
        if (this instanceof Scale) {
            return ((Scale) this).getValue().mo124139u();
        }
        if (this instanceof Slide) {
            return ((Slide) this).getValue().mo124139u();
        }
        throw new NoWhenBranchMatchedException();
    }
}
