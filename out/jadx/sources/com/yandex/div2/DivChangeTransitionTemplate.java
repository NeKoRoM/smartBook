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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0003\u0016\u0017\u0018B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0002\u0019\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div2/DivChangeTransitionTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivChangeTransition;", "<init>", "()V", "", "e", "()Ljava/lang/Object;", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "data", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivChangeTransition;", "", "c", "()Ljava/lang/String;", "type", "a", "Bounds", "Companion", "Set", "Lcom/yandex/div2/DivChangeTransitionTemplate$Bounds;", "Lcom/yandex/div2/DivChangeTransitionTemplate$Set;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivChangeTransitionTemplate implements JSONSerializable, JsonTemplate<DivChangeTransition> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final Function2 f137505b = new Function2<ParsingEnvironment, JSONObject, DivChangeTransitionTemplate>() { // from class: com.yandex.div2.DivChangeTransitionTemplate$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivChangeTransitionTemplate invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return DivChangeTransitionTemplate.Companion.m125069c(DivChangeTransitionTemplate.INSTANCE, env, false, it, 2, null);
        }
    };

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivChangeTransitionTemplate$Bounds;", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "Lcom/yandex/div2/DivChangeBoundsTransitionTemplate;", "value", "<init>", "(Lcom/yandex/div2/DivChangeBoundsTransitionTemplate;)V", "c", "Lcom/yandex/div2/DivChangeBoundsTransitionTemplate;", "f", "()Lcom/yandex/div2/DivChangeBoundsTransitionTemplate;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Bounds extends DivChangeTransitionTemplate {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final DivChangeBoundsTransitionTemplate value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bounds(DivChangeBoundsTransitionTemplate value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public DivChangeBoundsTransitionTemplate getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR)\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div2/DivChangeTransitionTemplate$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "", "topLevel", "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivChangeTransitionTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/json/ParsingEnvironment;ZLorg/json/JSONObject;)Lcom/yandex/div2/DivChangeTransitionTemplate;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ DivChangeTransitionTemplate m125069c(Companion companion, ParsingEnvironment parsingEnvironment, boolean z2, JSONObject jSONObject, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                z2 = false;
            }
            return companion.m125071b(parsingEnvironment, z2, jSONObject);
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m125070a() {
            return DivChangeTransitionTemplate.f137505b;
        }

        /* JADX INFO: renamed from: b */
        public final DivChangeTransitionTemplate m125071b(ParsingEnvironment env, boolean topLevel, JSONObject json) {
            String strM125065c;
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            String str = (String) JsonParserKt.m123395b(json, "type", null, env.getLogger(), env, 2, null);
            JsonTemplate jsonTemplate = env.getTemplates().get(str);
            DivChangeTransitionTemplate divChangeTransitionTemplate = jsonTemplate instanceof DivChangeTransitionTemplate ? (DivChangeTransitionTemplate) jsonTemplate : null;
            if (divChangeTransitionTemplate != null && (strM125065c = divChangeTransitionTemplate.m125065c()) != null) {
                str = strM125065c;
            }
            if (Intrinsics.m151739e(str, "set")) {
                return new Set(new DivChangeSetTransitionTemplate(env, (DivChangeSetTransitionTemplate) (divChangeTransitionTemplate != null ? divChangeTransitionTemplate.m125067e() : null), topLevel, json));
            }
            if (Intrinsics.m151739e(str, "change_bounds")) {
                return new Bounds(new DivChangeBoundsTransitionTemplate(env, (DivChangeBoundsTransitionTemplate) (divChangeTransitionTemplate != null ? divChangeTransitionTemplate.m125067e() : null), topLevel, json));
            }
            throw ParsingExceptionKt.m124167w(json, "type", str);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/DivChangeTransitionTemplate$Set;", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "Lcom/yandex/div2/DivChangeSetTransitionTemplate;", "value", "<init>", "(Lcom/yandex/div2/DivChangeSetTransitionTemplate;)V", "c", "Lcom/yandex/div2/DivChangeSetTransitionTemplate;", "f", "()Lcom/yandex/div2/DivChangeSetTransitionTemplate;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class Set extends DivChangeTransitionTemplate {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final DivChangeSetTransitionTemplate value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Set(DivChangeSetTransitionTemplate value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public DivChangeSetTransitionTemplate getValue() {
            return this.value;
        }
    }

    private DivChangeTransitionTemplate() {
    }

    public /* synthetic */ DivChangeTransitionTemplate(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public String m125065c() {
        if (this instanceof Set) {
            return "set";
        }
        if (this instanceof Bounds) {
            return "change_bounds";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public DivChangeTransition mo124140a(ParsingEnvironment env, JSONObject data) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(data, "data");
        if (this instanceof Set) {
            return new DivChangeTransition.Set(((Set) this).getValue().mo124140a(env, data));
        }
        if (this instanceof Bounds) {
            return new DivChangeTransition.Bounds(((Bounds) this).getValue().mo124140a(env, data));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: e */
    public Object m125067e() {
        if (this instanceof Set) {
            return ((Set) this).getValue();
        }
        if (this instanceof Bounds) {
            return ((Bounds) this).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() {
        if (this instanceof Set) {
            return ((Set) this).getValue().mo124139u();
        }
        if (this instanceof Bounds) {
            return ((Bounds) this).getValue().mo124139u();
        }
        throw new NoWhenBranchMatchedException();
    }
}
