package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinBeanDeserializerModifier;", "Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier;", "<init>", "()V", "Lcom/fasterxml/jackson/databind/DeserializationConfig;", "config", "Lcom/fasterxml/jackson/databind/BeanDescription;", "beanDesc", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "deserializer", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class KotlinBeanDeserializerModifier extends BeanDeserializerModifier {

    /* JADX INFO: renamed from: a */
    public static final KotlinBeanDeserializerModifier f71647a = new KotlinBeanDeserializerModifier();

    private KotlinBeanDeserializerModifier() {
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerModifier
    /* JADX INFO: renamed from: d */
    public JsonDeserializer mo63744d(DeserializationConfig config, BeanDescription beanDesc, JsonDeserializer deserializer) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(beanDesc, "beanDesc");
        Intrinsics.m151744j(deserializer, "deserializer");
        JsonDeserializer modifiedFromParent = super.mo63744d(config, beanDesc, deserializer);
        Class clsM62957q = beanDesc.m62957q();
        Intrinsics.m151743i(clsM62957q, "beanDesc.beanClass");
        Object objM65748b = KotlinBeanDeserializerModifierKt.m65748b(clsM62957q);
        if (objM65748b != null) {
            Intrinsics.m151743i(modifiedFromParent, "modifiedFromParent");
            return new KotlinObjectSingletonDeserializer(objM65748b, modifiedFromParent);
        }
        Intrinsics.m151743i(modifiedFromParent, "{\n            modifiedFromParent\n        }");
        return modifiedFromParent;
    }
}
