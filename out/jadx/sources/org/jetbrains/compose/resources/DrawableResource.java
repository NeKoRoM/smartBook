package org.jetbrains.compose.resources;

import androidx.compose.runtime.Immutable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lorg/jetbrains/compose/resources/DrawableResource;", "Lorg/jetbrains/compose/resources/Resource;", "id", "", "items", "", "Lorg/jetbrains/compose/resources/ResourceItem;", "(Ljava/lang/String;Ljava/util/Set;)V", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DrawableResource extends Resource {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawableResource(String id, Set items) {
        super(id, items, null);
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(items, "items");
    }
}
