package com.facebook.ads.internal.checkerframework.checker.nullness.qual;

import com.facebook.ads.internal.checkerframework.framework.qual.DefaultFor;
import com.facebook.ads.internal.checkerframework.framework.qual.DefaultInUncheckedCodeFor;
import com.facebook.ads.internal.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import com.facebook.ads.internal.checkerframework.framework.qual.QualifierForLiterals;
import com.facebook.ads.internal.checkerframework.framework.qual.SubtypeOf;
import com.facebook.ads.internal.checkerframework.framework.qual.UpperBoundFor;
import com.facebook.ads.redexgen.core.EnumC75137M;
import com.facebook.ads.redexgen.core.EnumC75237a;
import com.facebook.ads.redexgen.core.EnumC75247b;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: assets/audience_network.dex */
@SubtypeOf({MonotonicNonNull.class})
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@UpperBoundFor(typeKinds = {EnumC75237a.A0H, EnumC75237a.A0B, EnumC75237a.A03, EnumC75237a.A05, EnumC75237a.A07, EnumC75237a.A0A, EnumC75237a.A0D, EnumC75237a.A0I, EnumC75237a.A04})
@Retention(RetentionPolicy.RUNTIME)
@QualifierForLiterals({EnumC75137M.A0C})
@DefaultFor({EnumC75247b.A05})
@DefaultQualifierInHierarchy
@DefaultInUncheckedCodeFor({EnumC75247b.A0E, EnumC75247b.A0C})
@Documented
public @interface NonNull {
}
