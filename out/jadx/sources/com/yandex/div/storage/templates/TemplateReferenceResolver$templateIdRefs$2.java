package com.yandex.div.storage.templates;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a&\u0012\b\u0012\u00060\u0001j\u0002`\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0012\u0012\b\u0012\u00060\u0001j\u0002`\u0002\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"Ljava/util/HashMap;", "", "Lcom/yandex/div/storage/templates/TemplateHash;", "Lcom/yandex/div/storage/templates/TemplateHashIds;", "Lkotlin/collections/HashMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/HashMap;"}, m150672k = 3, m150673mv = {1, 5, 1})
@SourceDebugExtension
final class TemplateReferenceResolver$templateIdRefs$2 extends Lambda implements Function0<HashMap<String, TemplateHashIds>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ TemplateReferenceResolver f136637g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final HashMap invoke() {
        HashMap map = new HashMap(this.f136637g.templateHashRefs.size());
        for (Map.Entry entry : this.f136637g.templateHashRefs.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Object objM124419a = (TemplateHashIds) map.get(str2);
            if (objM124419a == null) {
                objM124419a = TemplateHashIds.Single.m124425a(TemplateHashIds.Single.m124426b(str));
            } else if (objM124419a instanceof TemplateHashIds.Single) {
                objM124419a = TemplateHashIds.Collection.m124419a(TemplateHashIds.Collection.m124420b(CollectionsKt.m151048t(((TemplateHashIds.Single) objM124419a).getId(), str)));
            } else {
                if (!(objM124419a instanceof TemplateHashIds.Collection)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((TemplateHashIds.Collection) objM124419a).getIds().add(str);
            }
            map.put(str2, objM124419a);
        }
        return map;
    }
}
