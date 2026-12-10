package com.kursx.smartbook.translation.google;

import com.kursx.smartbook.server.google.GoogleWordDefinitions;
import com.kursx.smartbook.translation.adapter.BodyItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/GoogleDefinitionItem;", "Lcom/kursx/smartbook/translation/adapter/BodyItem;", "Lcom/kursx/smartbook/server/google/GoogleWordDefinitions$Definition;", "definition", "<init>", "(Lcom/kursx/smartbook/server/google/GoogleWordDefinitions$Definition;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kursx/smartbook/server/google/GoogleWordDefinitions$Definition;", "()Lcom/kursx/smartbook/server/google/GoogleWordDefinitions$Definition;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class GoogleDefinitionItem implements BodyItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final GoogleWordDefinitions.Definition definition;

    public GoogleDefinitionItem(GoogleWordDefinitions.Definition definition) {
        Intrinsics.m151744j(definition, "definition");
        this.definition = definition;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final GoogleWordDefinitions.Definition getDefinition() {
        return this.definition;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GoogleDefinitionItem) && Intrinsics.m151739e(this.definition, ((GoogleDefinitionItem) other).definition);
    }

    public int hashCode() {
        return this.definition.hashCode();
    }

    public String toString() {
        return "GoogleDefinitionItem(definition=" + this.definition + ")";
    }
}
