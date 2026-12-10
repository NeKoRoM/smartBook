package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lorg/jetbrains/compose/resources/MissingResourceException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "path", "", "(Ljava/lang/String;)V", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class MissingResourceException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingResourceException(String path) {
        super("Missing resource with path: " + path);
        Intrinsics.m151744j(path, "path");
    }
}
