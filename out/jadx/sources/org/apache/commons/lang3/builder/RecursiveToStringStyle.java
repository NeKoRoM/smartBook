package org.apache.commons.lang3.builder;

import java.util.Collection;
import org.apache.commons.lang3.ClassUtils;

/* JADX INFO: loaded from: classes8.dex */
public class RecursiveToStringStyle extends ToStringStyle {
    /* JADX INFO: renamed from: D0 */
    protected boolean m163201D0(Class cls) {
        return true;
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: o */
    public void mo162995o(StringBuffer stringBuffer, String str, Object obj) {
        if (ClassUtils.m163067i(obj.getClass()) || String.class.equals(obj.getClass()) || !m163201D0(obj.getClass())) {
            super.mo162995o(stringBuffer, str, obj);
        } else {
            stringBuffer.append(ReflectionToStringBuilder.m163204s(obj, this));
        }
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    /* JADX INFO: renamed from: p */
    protected void mo163202p(StringBuffer stringBuffer, String str, Collection collection) {
        m163255b(stringBuffer, collection);
        m163235G(stringBuffer, collection);
        mo163200z(stringBuffer, str, collection.toArray());
    }
}
