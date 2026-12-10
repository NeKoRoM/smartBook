package com.arkivanov.decompose.extensions.compose.pages;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.decompose.ExperimentalDecomposeApi;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@ExperimentalFoundationApi
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation;", "", "Custom", "Default", "Disabled", "Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation$Custom;", "Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation$Default;", "Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation$Disabled;", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalDecomposeApi
public interface PagesScrollAnimation {

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation$Custom;", "Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation;", "Landroidx/compose/animation/core/AnimationSpec;", "", "a", "Landroidx/compose/animation/core/AnimationSpec;", "()Landroidx/compose/animation/core/AnimationSpec;", "spec", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Custom implements PagesScrollAnimation {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final AnimationSpec spec;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AnimationSpec getSpec() {
            return this.spec;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation$Default;", "Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final /* data */ class Default implements PagesScrollAnimation {

        /* JADX INFO: renamed from: a */
        public static final Default f61212a = new Default();

        private Default() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Default);
        }

        public int hashCode() {
            return 1531516425;
        }

        public String toString() {
            return "Default";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation$Disabled;", "Lcom/arkivanov/decompose/extensions/compose/pages/PagesScrollAnimation;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final /* data */ class Disabled implements PagesScrollAnimation {

        /* JADX INFO: renamed from: a */
        public static final Disabled f61213a = new Disabled();

        private Disabled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Disabled);
        }

        public int hashCode() {
            return -140971084;
        }

        public String toString() {
            return "Disabled";
        }
    }
}
