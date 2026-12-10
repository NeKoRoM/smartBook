package com.yandex.div.data;

import android.net.Uri;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.ObserverList;
import com.yandex.div.evaluable.types.Color;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.util.ConvertUtilsKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div2.BoolVariable;
import com.yandex.div2.NumberVariable;
import com.yandex.div2.StrVariable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b/0123456B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0012¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0004H\u0012¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0004H\u0012¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0004H\u0012¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0004H\u0012¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0004H\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0000H\u0014¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u0004H\u0017¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0000H\u0017¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010(R&\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001a0\u00190)8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0014\u0010.\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\u0082\u0001\b789:;<=>¨\u0006?"}, m150671d2 = {"Lcom/yandex/div/data/Variable;", "", "<init>", "()V", "", "", "i", "(Ljava/lang/String;)J", "", "g", "(Ljava/lang/String;)I", "", "e", "(Ljava/lang/String;)Z", "", "f", "(Ljava/lang/String;)D", "Landroid/net/Uri;", "j", "(Ljava/lang/String;)Landroid/net/Uri;", "Lorg/json/JSONObject;", "h", "(Ljava/lang/String;)Lorg/json/JSONObject;", "c", "()Ljava/lang/Object;", "Lkotlin/Function1;", "", "observer", "a", "(Lkotlin/jvm/functions/Function1;)V", CampaignEx.JSON_KEY_AD_K, "v", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/data/Variable;)V", "newValue", "l", "(Ljava/lang/String;)V", "from", "m", C13832nb.f102296q, "()Lorg/json/JSONObject;", "Lcom/yandex/div/core/ObserverList;", "Lcom/yandex/div/core/ObserverList;", "observers", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "ArrayVariable", "BooleanVariable", "ColorVariable", "DictVariable", "DoubleVariable", "IntegerVariable", "StringVariable", "UrlVariable", "Lcom/yandex/div/data/Variable$ArrayVariable;", "Lcom/yandex/div/data/Variable$BooleanVariable;", "Lcom/yandex/div/data/Variable$ColorVariable;", "Lcom/yandex/div/data/Variable$DictVariable;", "Lcom/yandex/div/data/Variable$DoubleVariable;", "Lcom/yandex/div/data/Variable$IntegerVariable;", "Lcom/yandex/div/data/Variable$StringVariable;", "Lcom/yandex/div/data/Variable$UrlVariable;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public abstract class Variable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ObserverList observers;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048\u0010@PX\u0090\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/data/Variable$ArrayVariable;", "Lcom/yandex/div/data/Variable;", "", "name", "Lorg/json/JSONArray;", "defaultValue", "<init>", "(Ljava/lang/String;Lorg/json/JSONArray;)V", "newValue", "", CampaignEx.JSON_KEY_AD_Q, "(Lorg/json/JSONArray;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Lorg/json/JSONArray;", "o", "()Lorg/json/JSONArray;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "r", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class ArrayVariable extends Variable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final JSONArray defaultValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private JSONArray value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ArrayVariable(String name, JSONArray defaultValue) {
            super(null);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(defaultValue, "defaultValue");
            this.name = name;
            this.defaultValue = defaultValue;
            this.value = getDefaultValue();
        }

        @Override // com.yandex.div.data.Variable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public JSONArray getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public JSONArray getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: q */
        public void m122829q(JSONArray newValue) {
            Intrinsics.m151744j(newValue, "newValue");
            m122830r(newValue);
        }

        /* JADX INFO: renamed from: r */
        public void m122830r(JSONArray value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(this.value, value)) {
                return;
            }
            this.value = value;
            m122822d(this);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048\u0010@PX\u0090\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/data/Variable$BooleanVariable;", "Lcom/yandex/div/data/Variable;", "", "name", "", "defaultValue", "<init>", "(Ljava/lang/String;Z)V", "newValue", "", CampaignEx.JSON_KEY_AD_Q, "(Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Z", "o", "()Z", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "r", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class BooleanVariable extends Variable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean defaultValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BooleanVariable(String name, boolean z2) {
            super(null);
            Intrinsics.m151744j(name, "name");
            this.name = name;
            this.defaultValue = z2;
            this.value = getDefaultValue();
        }

        @Override // com.yandex.div.data.Variable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public boolean getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public boolean getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: q */
        public void m122833q(boolean newValue) {
            m122834r(newValue);
        }

        /* JADX INFO: renamed from: r */
        public void m122834r(boolean z2) {
            if (this.value == z2) {
                return;
            }
            this.value = z2;
            m122822d(this);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R3\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b8\u0010@PX\u0090\u000eø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\f\u0082\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/data/Variable$ColorVariable;", "Lcom/yandex/div/data/Variable;", "", "name", "", "defaultValue", "<init>", "(Ljava/lang/String;I)V", "Lcom/yandex/div/evaluable/types/Color;", "newValue", "", CampaignEx.JSON_KEY_AD_Q, "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "I", "o", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "r", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class ColorVariable extends Variable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int defaultValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ColorVariable(String name, int i3) {
            super(null);
            Intrinsics.m151744j(name, "name");
            this.name = name;
            this.defaultValue = i3;
            this.value = Color.m123106d(getDefaultValue());
        }

        @Override // com.yandex.div.data.Variable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public int getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public int getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: q */
        public void m122837q(int newValue) {
            Integer num = (Integer) ParsingConvertersKt.m123467e().invoke(Color.m123105c(newValue));
            if (num != null) {
                m122838r(Color.m123106d(num.intValue()));
                return;
            }
            throw new VariableMutationException("Wrong value format for color variable: '" + ((Object) Color.m123112j(newValue)) + '\'', null, 2, null);
        }

        /* JADX INFO: renamed from: r */
        public void m122838r(int i3) {
            if (Color.m123108f(this.value, i3)) {
                return;
            }
            this.value = i3;
            m122822d(this);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048\u0010@PX\u0090\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/data/Variable$DictVariable;", "Lcom/yandex/div/data/Variable;", "", "name", "Lorg/json/JSONObject;", "defaultValue", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "newValue", "", CampaignEx.JSON_KEY_AD_Q, "(Lorg/json/JSONObject;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Lorg/json/JSONObject;", "o", "()Lorg/json/JSONObject;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "r", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class DictVariable extends Variable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final JSONObject defaultValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private JSONObject value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DictVariable(String name, JSONObject defaultValue) {
            super(null);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(defaultValue, "defaultValue");
            this.name = name;
            this.defaultValue = defaultValue;
            this.value = getDefaultValue();
        }

        @Override // com.yandex.div.data.Variable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public JSONObject getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public JSONObject getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: q */
        public void m122841q(JSONObject newValue) {
            Intrinsics.m151744j(newValue, "newValue");
            m122842r(newValue);
        }

        /* JADX INFO: renamed from: r */
        public void m122842r(JSONObject value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(this.value, value)) {
                return;
            }
            this.value = value;
            m122822d(this);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048\u0010@PX\u0090\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/data/Variable$DoubleVariable;", "Lcom/yandex/div/data/Variable;", "", "name", "", "defaultValue", "<init>", "(Ljava/lang/String;D)V", "newValue", "", CampaignEx.JSON_KEY_AD_Q, "(D)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "D", "o", "()D", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "r", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class DoubleVariable extends Variable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final double defaultValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private double value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DoubleVariable(String name, double d3) {
            super(null);
            Intrinsics.m151744j(name, "name");
            this.name = name;
            this.defaultValue = d3;
            this.value = getDefaultValue();
        }

        @Override // com.yandex.div.data.Variable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public double getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public double getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: q */
        public void m122845q(double newValue) {
            m122846r(newValue);
        }

        /* JADX INFO: renamed from: r */
        public void m122846r(double d3) {
            if (this.value == d3) {
                return;
            }
            this.value = d3;
            m122822d(this);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048\u0010@PX\u0090\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/data/Variable$IntegerVariable;", "Lcom/yandex/div/data/Variable;", "", "name", "", "defaultValue", "<init>", "(Ljava/lang/String;J)V", "newValue", "", CampaignEx.JSON_KEY_AD_Q, "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "J", "o", "()J", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "r", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class IntegerVariable extends Variable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final long defaultValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private long value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntegerVariable(String name, long j3) {
            super(null);
            Intrinsics.m151744j(name, "name");
            this.name = name;
            this.defaultValue = j3;
            this.value = getDefaultValue();
        }

        @Override // com.yandex.div.data.Variable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public long getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public long getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: q */
        public void m122849q(long newValue) {
            m122850r(newValue);
        }

        /* JADX INFO: renamed from: r */
        public void m122850r(long j3) {
            if (this.value == j3) {
                return;
            }
            this.value = j3;
            m122822d(this);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\u000b\u0010\tR*\u0010\f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00028\u0010@PX\u0090\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/data/Variable$StringVariable;", "Lcom/yandex/div/data/Variable;", "", "name", "defaultValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "o", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;)V", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class StringVariable extends Variable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String defaultValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringVariable(String name, String defaultValue) {
            super(null);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(defaultValue, "defaultValue");
            this.name = name;
            this.defaultValue = defaultValue;
            this.value = getDefaultValue();
        }

        @Override // com.yandex.div.data.Variable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public String getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: q */
        public void m122853q(String value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(this.value, value)) {
                return;
            }
            this.value = value;
            m122822d(this);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048\u0010@PX\u0090\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/data/Variable$UrlVariable;", "Lcom/yandex/div/data/Variable;", "", "name", "Landroid/net/Uri;", "defaultValue", "<init>", "(Ljava/lang/String;Landroid/net/Uri;)V", "newValue", "", CampaignEx.JSON_KEY_AD_Q, "(Landroid/net/Uri;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Landroid/net/Uri;", "o", "()Landroid/net/Uri;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, "r", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class UrlVariable extends Variable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Uri defaultValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Uri value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UrlVariable(String name, Uri defaultValue) {
            super(null);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(defaultValue, "defaultValue");
            this.name = name;
            this.defaultValue = defaultValue;
            this.value = getDefaultValue();
        }

        @Override // com.yandex.div.data.Variable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public Uri getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public Uri getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: q */
        public void m122856q(Uri newValue) {
            Intrinsics.m151744j(newValue, "newValue");
            m122857r(newValue);
        }

        /* JADX INFO: renamed from: r */
        public void m122857r(Uri value) {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(this.value, value)) {
                return;
            }
            this.value = value;
            m122822d(this);
        }
    }

    private Variable() {
        this.observers = new ObserverList();
    }

    public /* synthetic */ Variable(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: e */
    private boolean m122813e(String str) {
        try {
            Boolean boolN1 = StringsKt.m158042n1(str);
            return boolN1 != null ? boolN1.booleanValue() : ConvertUtilsKt.m123530b(m122815g(str));
        } catch (IllegalArgumentException e3) {
            throw new VariableMutationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: f */
    private double m122814f(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e3) {
            throw new VariableMutationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: g */
    private int m122815g(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e3) {
            throw new VariableMutationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: h */
    private JSONObject m122816h(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e3) {
            throw new VariableMutationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: i */
    private long m122817i(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e3) {
            throw new VariableMutationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: j */
    private Uri m122818j(String str) {
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.m151743i(uri, "{\n            Uri.parse(this)\n        }");
            return uri;
        } catch (IllegalArgumentException e3) {
            throw new VariableMutationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m122819a(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.observers.m120098f(observer);
    }

    /* JADX INFO: renamed from: b */
    public abstract String getName();

    /* JADX INFO: renamed from: c */
    public Object m122821c() {
        if (this instanceof StringVariable) {
            return ((StringVariable) this).getValue();
        }
        if (this instanceof IntegerVariable) {
            return Long.valueOf(((IntegerVariable) this).getValue());
        }
        if (this instanceof BooleanVariable) {
            return Boolean.valueOf(((BooleanVariable) this).getValue());
        }
        if (this instanceof DoubleVariable) {
            return Double.valueOf(((DoubleVariable) this).getValue());
        }
        if (this instanceof ColorVariable) {
            return Color.m123105c(((ColorVariable) this).getValue());
        }
        if (this instanceof UrlVariable) {
            return ((UrlVariable) this).getValue();
        }
        if (this instanceof DictVariable) {
            return ((DictVariable) this).getValue();
        }
        if (this instanceof ArrayVariable) {
            return ((ArrayVariable) this).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    protected void m122822d(Variable v2) {
        Intrinsics.m151744j(v2, "v");
        Assert.m123216e();
        Iterator<E> it = this.observers.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(v2);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m122823k(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.observers.m120099m(observer);
    }

    /* JADX INFO: renamed from: l */
    public void m122824l(String newValue) {
        Intrinsics.m151744j(newValue, "newValue");
        if (this instanceof StringVariable) {
            ((StringVariable) this).m122853q(newValue);
            return;
        }
        if (this instanceof IntegerVariable) {
            ((IntegerVariable) this).m122850r(m122817i(newValue));
            return;
        }
        if (this instanceof BooleanVariable) {
            ((BooleanVariable) this).m122834r(m122813e(newValue));
            return;
        }
        if (this instanceof DoubleVariable) {
            ((DoubleVariable) this).m122846r(m122814f(newValue));
            return;
        }
        if (!(this instanceof ColorVariable)) {
            if (this instanceof UrlVariable) {
                ((UrlVariable) this).m122857r(m122818j(newValue));
                return;
            } else if (this instanceof DictVariable) {
                ((DictVariable) this).m122842r(m122816h(newValue));
                return;
            } else {
                if (!(this instanceof ArrayVariable)) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new VariableMutationException("Url action set_variable not allowed for arrays, use property \"typed\" instead", null, 2, null);
            }
        }
        Integer num = (Integer) ParsingConvertersKt.m123467e().invoke(newValue);
        if (num != null) {
            ((ColorVariable) this).m122838r(Color.m123106d(num.intValue()));
        } else {
            throw new VariableMutationException("Wrong value format for color variable: '" + newValue + '\'', null, 2, null);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m122825m(Variable from) {
        Intrinsics.m151744j(from, "from");
        if ((this instanceof StringVariable) && (from instanceof StringVariable)) {
            ((StringVariable) this).m122853q(((StringVariable) from).getValue());
            return;
        }
        if ((this instanceof IntegerVariable) && (from instanceof IntegerVariable)) {
            ((IntegerVariable) this).m122850r(((IntegerVariable) from).getValue());
            return;
        }
        if ((this instanceof BooleanVariable) && (from instanceof BooleanVariable)) {
            ((BooleanVariable) this).m122834r(((BooleanVariable) from).getValue());
            return;
        }
        if ((this instanceof DoubleVariable) && (from instanceof DoubleVariable)) {
            ((DoubleVariable) this).m122846r(((DoubleVariable) from).getValue());
            return;
        }
        if ((this instanceof ColorVariable) && (from instanceof ColorVariable)) {
            ((ColorVariable) this).m122838r(((ColorVariable) from).getValue());
            return;
        }
        if ((this instanceof UrlVariable) && (from instanceof UrlVariable)) {
            ((UrlVariable) this).m122857r(((UrlVariable) from).getValue());
            return;
        }
        if ((this instanceof DictVariable) && (from instanceof DictVariable)) {
            ((DictVariable) this).m122842r(((DictVariable) from).getValue());
            return;
        }
        if ((this instanceof ArrayVariable) && (from instanceof ArrayVariable)) {
            ((ArrayVariable) this).m122830r(((ArrayVariable) from).getValue());
            return;
        }
        throw new VariableMutationException("Setting value to " + this + " from " + from + " not supported!", null, 2, null);
    }

    /* JADX INFO: renamed from: n */
    public JSONObject m122826n() {
        JSONSerializable urlVariable;
        if (this instanceof ArrayVariable) {
            urlVariable = new com.yandex.div2.ArrayVariable(getName(), ((ArrayVariable) this).getValue());
        } else if (this instanceof BooleanVariable) {
            urlVariable = new BoolVariable(getName(), ((BooleanVariable) this).getValue());
        } else if (this instanceof ColorVariable) {
            urlVariable = new com.yandex.div2.ColorVariable(getName(), ((ColorVariable) this).getValue());
        } else if (this instanceof DictVariable) {
            urlVariable = new com.yandex.div2.DictVariable(getName(), ((DictVariable) this).getValue());
        } else if (this instanceof DoubleVariable) {
            urlVariable = new NumberVariable(getName(), ((DoubleVariable) this).getValue());
        } else if (this instanceof IntegerVariable) {
            urlVariable = new com.yandex.div2.IntegerVariable(getName(), ((IntegerVariable) this).getValue());
        } else if (this instanceof StringVariable) {
            urlVariable = new StrVariable(getName(), ((StringVariable) this).getValue());
        } else {
            if (!(this instanceof UrlVariable)) {
                throw new NoWhenBranchMatchedException();
            }
            urlVariable = new com.yandex.div2.UrlVariable(getName(), ((UrlVariable) this).getValue());
        }
        JSONObject jSONObjectMo124139u = urlVariable.mo124139u();
        Intrinsics.m151743i(jSONObjectMo124139u, "serializable.writeToJSON()");
        return jSONObjectMo124139u;
    }
}
