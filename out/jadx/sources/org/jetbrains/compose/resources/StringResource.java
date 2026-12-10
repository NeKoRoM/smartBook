package org.jetbrains.compose.resources;

import androidx.compose.runtime.Immutable;
import com.json.C14170v8;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lorg/jetbrains/compose/resources/StringResource;", "Lorg/jetbrains/compose/resources/Resource;", "", "id", C14170v8.h.f104159W, "", "Lorg/jetbrains/compose/resources/ResourceItem;", "items", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "c", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class StringResource extends Resource {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String key;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringResource(String id, String key, Set items) {
        super(id, items, null);
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(items, "items");
        this.key = key;
    }
}
