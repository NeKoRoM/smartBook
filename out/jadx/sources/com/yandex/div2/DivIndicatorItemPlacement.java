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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u00012\u00020\u0002:\u0003\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div2/DivIndicatorItemPlacement;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "<init>", "()V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Ljava/lang/Integer;", "_hash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "Default", "Stretch", "Lcom/yandex/div2/DivIndicatorItemPlacement$Default;", "Lcom/yandex/div2/DivIndicatorItemPlacement$Stretch;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivIndicatorItemPlacement implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final Function2 f139875c = new Function2<ParsingEnvironment, JSONObject, DivIndicatorItemPlacement>() { // from class: com.yandex.div2.DivIndicatorItemPlacement$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivIndicatorItemPlacement invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return DivIndicatorItemPlacement.INSTANCE.m126653a(env, it);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivIndicatorItemPlacement$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivIndicatorItemPlacement;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivIndicatorItemPlacement;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivIndicatorItemPlacement m126653a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            String str = (String) JsonParserKt.m123395b(json, "type", null, env.getLogger(), env, 2, null);
            if (Intrinsics.m151739e(str, "default")) {
                return new Default(DivDefaultIndicatorItemPlacement.INSTANCE.m125518a(env, json));
            }
            if (Intrinsics.m151739e(str, "stretch")) {
                return new Stretch(DivStretchIndicatorItemPlacement.INSTANCE.m128501a(env, json));
            }
            JsonTemplate jsonTemplateMo124141a = env.getTemplates().mo124141a(str, json);
            DivIndicatorItemPlacementTemplate divIndicatorItemPlacementTemplate = jsonTemplateMo124141a instanceof DivIndicatorItemPlacementTemplate ? (DivIndicatorItemPlacementTemplate) jsonTemplateMo124141a : null;
            if (divIndicatorItemPlacementTemplate != null) {
                return divIndicatorItemPlacementTemplate.mo124140a(env, json);
            }
            throw ParsingExceptionKt.m124167w(json, "type", str);
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m126654b() {
            return DivIndicatorItemPlacement.f139875c;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivIndicatorItemPlacement$Default;", "Lcom/yandex/div2/DivIndicatorItemPlacement;", "Lcom/yandex/div2/DivDefaultIndicatorItemPlacement;", "value", "<init>", "(Lcom/yandex/div2/DivDefaultIndicatorItemPlacement;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivDefaultIndicatorItemPlacement;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivDefaultIndicatorItemPlacement;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Default extends DivIndicatorItemPlacement {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final DivDefaultIndicatorItemPlacement value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Default(DivDefaultIndicatorItemPlacement value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public DivDefaultIndicatorItemPlacement getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivIndicatorItemPlacement$Stretch;", "Lcom/yandex/div2/DivIndicatorItemPlacement;", "Lcom/yandex/div2/DivStretchIndicatorItemPlacement;", "value", "<init>", "(Lcom/yandex/div2/DivStretchIndicatorItemPlacement;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivStretchIndicatorItemPlacement;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivStretchIndicatorItemPlacement;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Stretch extends DivIndicatorItemPlacement {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final DivStretchIndicatorItemPlacement value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Stretch(DivStretchIndicatorItemPlacement value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public DivStretchIndicatorItemPlacement getValue() {
            return this.value;
        }
    }

    private DivIndicatorItemPlacement() {
    }

    public /* synthetic */ DivIndicatorItemPlacement(DefaultConstructorMarker defaultConstructorMarker) {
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
        if (this instanceof Default) {
            iMo122799c = ((Default) this).getValue().mo122799c();
        } else {
            if (!(this instanceof Stretch)) {
                throw new NoWhenBranchMatchedException();
            }
            iMo122799c = ((Stretch) this).getValue().mo122799c();
        }
        int i3 = iHashCode + iMo122799c;
        this._hash = Integer.valueOf(i3);
        return i3;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() {
        if (this instanceof Default) {
            return ((Default) this).getValue().mo124139u();
        }
        if (this instanceof Stretch) {
            return ((Stretch) this).getValue().mo124139u();
        }
        throw new NoWhenBranchMatchedException();
    }
}
