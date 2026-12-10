package org.jetbrains.compose.resources.plural;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRuleParseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "description", "", C14170v8.h.f104147L, "", "(Ljava/lang/String;I)V", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class PluralRuleParseException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluralRuleParseException(String description, int i3) {
        super("Invalid syntax at position " + i3 + ": " + description);
        Intrinsics.m151744j(description, "description");
    }
}
