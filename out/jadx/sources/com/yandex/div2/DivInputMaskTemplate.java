package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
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
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0004\u0016\u0017\u0018\u0019B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0003\u001a\u001b\u001c¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div2/DivInputMaskTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivInputMask;", "<init>", "()V", "", "e", "()Ljava/lang/Object;", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "data", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivInputMask;", "", "c", "()Ljava/lang/String;", "type", "a", "Companion", "Currency", "FixedLength", "Phone", "Lcom/yandex/div2/DivInputMaskTemplate$Currency;", "Lcom/yandex/div2/DivInputMaskTemplate$FixedLength;", "Lcom/yandex/div2/DivInputMaskTemplate$Phone;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivInputMaskTemplate implements JSONSerializable, JsonTemplate<DivInputMask> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final Function2 f140191b = new Function2<ParsingEnvironment, JSONObject, DivInputMaskTemplate>() { // from class: com.yandex.div2.DivInputMaskTemplate$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivInputMaskTemplate invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return DivInputMaskTemplate.Companion.m126867c(DivInputMaskTemplate.INSTANCE, env, false, it, 2, null);
        }
    };

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR)\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div2/DivInputMaskTemplate$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "", "topLevel", "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivInputMaskTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/json/ParsingEnvironment;ZLorg/json/JSONObject;)Lcom/yandex/div2/DivInputMaskTemplate;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ DivInputMaskTemplate m126867c(Companion companion, ParsingEnvironment parsingEnvironment, boolean z2, JSONObject jSONObject, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                z2 = false;
            }
            return companion.m126869b(parsingEnvironment, z2, jSONObject);
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m126868a() {
            return DivInputMaskTemplate.f140191b;
        }

        /* JADX INFO: renamed from: b */
        public final DivInputMaskTemplate m126869b(ParsingEnvironment env, boolean topLevel, JSONObject json) {
            String strM126864c;
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            String str = (String) JsonParserKt.m123395b(json, "type", null, env.getLogger(), env, 2, null);
            JsonTemplate jsonTemplate = env.getTemplates().get(str);
            DivInputMaskTemplate divInputMaskTemplate = jsonTemplate instanceof DivInputMaskTemplate ? (DivInputMaskTemplate) jsonTemplate : null;
            if (divInputMaskTemplate != null && (strM126864c = divInputMaskTemplate.m126864c()) != null) {
                str = strM126864c;
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 106642798) {
                if (iHashCode != 393594385) {
                    if (iHashCode == 575402001 && str.equals("currency")) {
                        return new Currency(new DivCurrencyInputMaskTemplate(env, (DivCurrencyInputMaskTemplate) (divInputMaskTemplate != null ? divInputMaskTemplate.m126866e() : null), topLevel, json));
                    }
                } else if (str.equals("fixed_length")) {
                    return new FixedLength(new DivFixedLengthInputMaskTemplate(env, (DivFixedLengthInputMaskTemplate) (divInputMaskTemplate != null ? divInputMaskTemplate.m126866e() : null), topLevel, json));
                }
            } else if (str.equals("phone")) {
                return new Phone(new DivPhoneInputMaskTemplate(env, (DivPhoneInputMaskTemplate) (divInputMaskTemplate != null ? divInputMaskTemplate.m126866e() : null), topLevel, json));
            }
            throw ParsingExceptionKt.m124167w(json, "type", str);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivInputMaskTemplate$Currency;", "Lcom/yandex/div2/DivInputMaskTemplate;", "Lcom/yandex/div2/DivCurrencyInputMaskTemplate;", "value", "<init>", "(Lcom/yandex/div2/DivCurrencyInputMaskTemplate;)V", "c", "Lcom/yandex/div2/DivCurrencyInputMaskTemplate;", "f", "()Lcom/yandex/div2/DivCurrencyInputMaskTemplate;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Currency extends DivInputMaskTemplate {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final DivCurrencyInputMaskTemplate value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Currency(DivCurrencyInputMaskTemplate value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public DivCurrencyInputMaskTemplate getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivInputMaskTemplate$FixedLength;", "Lcom/yandex/div2/DivInputMaskTemplate;", "Lcom/yandex/div2/DivFixedLengthInputMaskTemplate;", "value", "<init>", "(Lcom/yandex/div2/DivFixedLengthInputMaskTemplate;)V", "c", "Lcom/yandex/div2/DivFixedLengthInputMaskTemplate;", "f", "()Lcom/yandex/div2/DivFixedLengthInputMaskTemplate;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class FixedLength extends DivInputMaskTemplate {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final DivFixedLengthInputMaskTemplate value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FixedLength(DivFixedLengthInputMaskTemplate value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public DivFixedLengthInputMaskTemplate getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivInputMaskTemplate$Phone;", "Lcom/yandex/div2/DivInputMaskTemplate;", "Lcom/yandex/div2/DivPhoneInputMaskTemplate;", "value", "<init>", "(Lcom/yandex/div2/DivPhoneInputMaskTemplate;)V", "c", "Lcom/yandex/div2/DivPhoneInputMaskTemplate;", "f", "()Lcom/yandex/div2/DivPhoneInputMaskTemplate;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Phone extends DivInputMaskTemplate {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final DivPhoneInputMaskTemplate value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Phone(DivPhoneInputMaskTemplate value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public DivPhoneInputMaskTemplate getValue() {
            return this.value;
        }
    }

    private DivInputMaskTemplate() {
    }

    public /* synthetic */ DivInputMaskTemplate(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public String m126864c() {
        if (this instanceof FixedLength) {
            return "fixed_length";
        }
        if (this instanceof Currency) {
            return "currency";
        }
        if (this instanceof Phone) {
            return "phone";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public DivInputMask mo124140a(ParsingEnvironment env, JSONObject data) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(data, "data");
        if (this instanceof FixedLength) {
            return new DivInputMask.FixedLength(((FixedLength) this).getValue().mo124140a(env, data));
        }
        if (this instanceof Currency) {
            return new DivInputMask.Currency(((Currency) this).getValue().mo124140a(env, data));
        }
        if (this instanceof Phone) {
            return new DivInputMask.Phone(((Phone) this).getValue().mo124140a(env, data));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: e */
    public Object m126866e() {
        if (this instanceof FixedLength) {
            return ((FixedLength) this).getValue();
        }
        if (this instanceof Currency) {
            return ((Currency) this).getValue();
        }
        if (this instanceof Phone) {
            return ((Phone) this).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() {
        if (this instanceof FixedLength) {
            return ((FixedLength) this).getValue().mo124139u();
        }
        if (this instanceof Currency) {
            return ((Currency) this).getValue().mo124139u();
        }
        if (this instanceof Phone) {
            return ((Phone) this).getValue().mo124139u();
        }
        throw new NoWhenBranchMatchedException();
    }
}
