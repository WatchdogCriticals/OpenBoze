/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap
 *  net.minecraft.network.protocol.common.ClientboundClearDialogPacket
 *  net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket
 *  net.minecraft.network.protocol.common.ClientboundCustomReportDetailsPacket
 *  net.minecraft.network.protocol.common.ClientboundDisconnectPacket
 *  net.minecraft.network.protocol.common.ClientboundKeepAlivePacket
 *  net.minecraft.network.protocol.common.ClientboundPingPacket
 *  net.minecraft.network.protocol.common.ClientboundResourcePackPopPacket
 *  net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket
 *  net.minecraft.network.protocol.common.ClientboundServerLinksPacket
 *  net.minecraft.network.protocol.common.ClientboundShowDialogPacket
 *  net.minecraft.network.protocol.common.ClientboundStoreCookiePacket
 *  net.minecraft.network.protocol.common.ClientboundTransferPacket
 *  net.minecraft.network.protocol.common.ClientboundUpdateTagsPacket
 *  net.minecraft.network.protocol.common.ServerboundClientInformationPacket
 *  net.minecraft.network.protocol.common.ServerboundCustomClickActionPacket
 *  net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket
 *  net.minecraft.network.protocol.common.ServerboundKeepAlivePacket
 *  net.minecraft.network.protocol.common.ServerboundPongPacket
 *  net.minecraft.network.protocol.common.ServerboundResourcePackPacket
 *  net.minecraft.network.protocol.configuration.ClientboundFinishConfigurationPacket
 *  net.minecraft.network.protocol.configuration.ClientboundRegistryDataPacket
 *  net.minecraft.network.protocol.configuration.ClientboundResetChatPacket
 *  net.minecraft.network.protocol.configuration.ClientboundSelectKnownPacks
 *  net.minecraft.network.protocol.configuration.ClientboundUpdateEnabledFeaturesPacket
 *  net.minecraft.network.protocol.configuration.ServerboundFinishConfigurationPacket
 *  net.minecraft.network.protocol.configuration.ServerboundSelectKnownPacks
 *  net.minecraft.network.protocol.cookie.ClientboundCookieRequestPacket
 *  net.minecraft.network.protocol.cookie.ServerboundCookieResponsePacket
 *  net.minecraft.network.protocol.game.ClientboundAddEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundAnimatePacket
 *  net.minecraft.network.protocol.game.ClientboundAwardStatsPacket
 *  net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket
 *  net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket
 *  net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket
 *  net.minecraft.network.protocol.game.ClientboundBlockEventPacket
 *  net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundBossEventPacket
 *  net.minecraft.network.protocol.game.ClientboundChangeDifficultyPacket
 *  net.minecraft.network.protocol.game.ClientboundChunkBatchFinishedPacket
 *  net.minecraft.network.protocol.game.ClientboundChunkBatchStartPacket
 *  net.minecraft.network.protocol.game.ClientboundChunksBiomesPacket
 *  net.minecraft.network.protocol.game.ClientboundClearTitlesPacket
 *  net.minecraft.network.protocol.game.ClientboundCommandSuggestionsPacket
 *  net.minecraft.network.protocol.game.ClientboundCommandsPacket
 *  net.minecraft.network.protocol.game.ClientboundContainerClosePacket
 *  net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket
 *  net.minecraft.network.protocol.game.ClientboundContainerSetDataPacket
 *  net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket
 *  net.minecraft.network.protocol.game.ClientboundCooldownPacket
 *  net.minecraft.network.protocol.game.ClientboundCustomChatCompletionsPacket
 *  net.minecraft.network.protocol.game.ClientboundDamageEventPacket
 *  net.minecraft.network.protocol.game.ClientboundDebugSamplePacket
 *  net.minecraft.network.protocol.game.ClientboundDeleteChatPacket
 *  net.minecraft.network.protocol.game.ClientboundDisguisedChatPacket
 *  net.minecraft.network.protocol.game.ClientboundEntityEventPacket
 *  net.minecraft.network.protocol.game.ClientboundEntityPositionSyncPacket
 *  net.minecraft.network.protocol.game.ClientboundExplodePacket
 *  net.minecraft.network.protocol.game.ClientboundForgetLevelChunkPacket
 *  net.minecraft.network.protocol.game.ClientboundGameEventPacket
 *  net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket
 *  net.minecraft.network.protocol.game.ClientboundInitializeBorderPacket
 *  net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket
 *  net.minecraft.network.protocol.game.ClientboundLevelEventPacket
 *  net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket
 *  net.minecraft.network.protocol.game.ClientboundLightUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundLoginPacket
 *  net.minecraft.network.protocol.game.ClientboundMapItemDataPacket
 *  net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket
 *  net.minecraft.network.protocol.game.ClientboundMountScreenOpenPacket
 *  net.minecraft.network.protocol.game.ClientboundMoveEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundMoveEntityPacket$Pos
 *  net.minecraft.network.protocol.game.ClientboundMoveEntityPacket$PosRot
 *  net.minecraft.network.protocol.game.ClientboundMoveEntityPacket$Rot
 *  net.minecraft.network.protocol.game.ClientboundMoveMinecartPacket
 *  net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket
 *  net.minecraft.network.protocol.game.ClientboundOpenBookPacket
 *  net.minecraft.network.protocol.game.ClientboundOpenScreenPacket
 *  net.minecraft.network.protocol.game.ClientboundOpenSignEditorPacket
 *  net.minecraft.network.protocol.game.ClientboundPlaceGhostRecipePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerChatPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerCombatEndPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerCombatEnterPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerLookAtPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerRotationPacket
 *  net.minecraft.network.protocol.game.ClientboundProjectilePowerPacket
 *  net.minecraft.network.protocol.game.ClientboundRecipeBookAddPacket
 *  net.minecraft.network.protocol.game.ClientboundRecipeBookRemovePacket
 *  net.minecraft.network.protocol.game.ClientboundRecipeBookSettingsPacket
 *  net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket
 *  net.minecraft.network.protocol.game.ClientboundRemoveMobEffectPacket
 *  net.minecraft.network.protocol.game.ClientboundResetScorePacket
 *  net.minecraft.network.protocol.game.ClientboundRespawnPacket
 *  net.minecraft.network.protocol.game.ClientboundRotateHeadPacket
 *  net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundSelectAdvancementsTabPacket
 *  net.minecraft.network.protocol.game.ClientboundServerDataPacket
 *  net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket
 *  net.minecraft.network.protocol.game.ClientboundSetBorderCenterPacket
 *  net.minecraft.network.protocol.game.ClientboundSetBorderLerpSizePacket
 *  net.minecraft.network.protocol.game.ClientboundSetBorderSizePacket
 *  net.minecraft.network.protocol.game.ClientboundSetBorderWarningDelayPacket
 *  net.minecraft.network.protocol.game.ClientboundSetBorderWarningDistancePacket
 *  net.minecraft.network.protocol.game.ClientboundSetCameraPacket
 *  net.minecraft.network.protocol.game.ClientboundSetChunkCacheCenterPacket
 *  net.minecraft.network.protocol.game.ClientboundSetChunkCacheRadiusPacket
 *  net.minecraft.network.protocol.game.ClientboundSetCursorItemPacket
 *  net.minecraft.network.protocol.game.ClientboundSetDefaultSpawnPositionPacket
 *  net.minecraft.network.protocol.game.ClientboundSetDisplayObjectivePacket
 *  net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket
 *  net.minecraft.network.protocol.game.ClientboundSetEntityLinkPacket
 *  net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket
 *  net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket
 *  net.minecraft.network.protocol.game.ClientboundSetExperiencePacket
 *  net.minecraft.network.protocol.game.ClientboundSetHealthPacket
 *  net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket
 *  net.minecraft.network.protocol.game.ClientboundSetObjectivePacket
 *  net.minecraft.network.protocol.game.ClientboundSetPassengersPacket
 *  net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket
 *  net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket
 *  net.minecraft.network.protocol.game.ClientboundSetScorePacket
 *  net.minecraft.network.protocol.game.ClientboundSetSimulationDistancePacket
 *  net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket
 *  net.minecraft.network.protocol.game.ClientboundSetTimePacket
 *  net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket
 *  net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket
 *  net.minecraft.network.protocol.game.ClientboundSoundEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundSoundPacket
 *  net.minecraft.network.protocol.game.ClientboundStartConfigurationPacket
 *  net.minecraft.network.protocol.game.ClientboundStopSoundPacket
 *  net.minecraft.network.protocol.game.ClientboundSystemChatPacket
 *  net.minecraft.network.protocol.game.ClientboundTabListPacket
 *  net.minecraft.network.protocol.game.ClientboundTagQueryPacket
 *  net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundTestInstanceBlockStatus
 *  net.minecraft.network.protocol.game.ClientboundTickingStatePacket
 *  net.minecraft.network.protocol.game.ClientboundTickingStepPacket
 *  net.minecraft.network.protocol.game.ClientboundTrackedWaypointPacket
 *  net.minecraft.network.protocol.game.ClientboundUpdateAdvancementsPacket
 *  net.minecraft.network.protocol.game.ClientboundUpdateAttributesPacket
 *  net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket
 *  net.minecraft.network.protocol.game.ClientboundUpdateRecipesPacket
 *  net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket
 *  net.minecraft.network.protocol.game.ServerboundBlockEntityTagQueryPacket
 *  net.minecraft.network.protocol.game.ServerboundChangeDifficultyPacket
 *  net.minecraft.network.protocol.game.ServerboundChangeGameModePacket
 *  net.minecraft.network.protocol.game.ServerboundChatAckPacket
 *  net.minecraft.network.protocol.game.ServerboundChatCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket
 *  net.minecraft.network.protocol.game.ServerboundChatPacket
 *  net.minecraft.network.protocol.game.ServerboundChatSessionUpdatePacket
 *  net.minecraft.network.protocol.game.ServerboundChunkBatchReceivedPacket
 *  net.minecraft.network.protocol.game.ServerboundClientCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundClientTickEndPacket
 *  net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket
 *  net.minecraft.network.protocol.game.ServerboundConfigurationAcknowledgedPacket
 *  net.minecraft.network.protocol.game.ServerboundContainerButtonClickPacket
 *  net.minecraft.network.protocol.game.ServerboundContainerClickPacket
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.network.protocol.game.ServerboundContainerSlotStateChangedPacket
 *  net.minecraft.network.protocol.game.ServerboundDebugSubscriptionRequestPacket
 *  net.minecraft.network.protocol.game.ServerboundEditBookPacket
 *  net.minecraft.network.protocol.game.ServerboundEntityTagQueryPacket
 *  net.minecraft.network.protocol.game.ServerboundInteractPacket
 *  net.minecraft.network.protocol.game.ServerboundJigsawGeneratePacket
 *  net.minecraft.network.protocol.game.ServerboundLockDifficultyPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Rot
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$StatusOnly
 *  net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket
 *  net.minecraft.network.protocol.game.ServerboundPaddleBoatPacket
 *  net.minecraft.network.protocol.game.ServerboundPickItemFromBlockPacket
 *  net.minecraft.network.protocol.game.ServerboundPickItemFromEntityPacket
 *  net.minecraft.network.protocol.game.ServerboundPlaceRecipePacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerAbilitiesPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerInputPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerLoadedPacket
 *  net.minecraft.network.protocol.game.ServerboundRecipeBookChangeSettingsPacket
 *  net.minecraft.network.protocol.game.ServerboundRecipeBookSeenRecipePacket
 *  net.minecraft.network.protocol.game.ServerboundRenameItemPacket
 *  net.minecraft.network.protocol.game.ServerboundSeenAdvancementsPacket
 *  net.minecraft.network.protocol.game.ServerboundSelectBundleItemPacket
 *  net.minecraft.network.protocol.game.ServerboundSelectTradePacket
 *  net.minecraft.network.protocol.game.ServerboundSetBeaconPacket
 *  net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
 *  net.minecraft.network.protocol.game.ServerboundSetCommandBlockPacket
 *  net.minecraft.network.protocol.game.ServerboundSetCommandMinecartPacket
 *  net.minecraft.network.protocol.game.ServerboundSetCreativeModeSlotPacket
 *  net.minecraft.network.protocol.game.ServerboundSetJigsawBlockPacket
 *  net.minecraft.network.protocol.game.ServerboundSetStructureBlockPacket
 *  net.minecraft.network.protocol.game.ServerboundSetTestBlockPacket
 *  net.minecraft.network.protocol.game.ServerboundSignUpdatePacket
 *  net.minecraft.network.protocol.game.ServerboundSwingPacket
 *  net.minecraft.network.protocol.game.ServerboundTeleportToEntityPacket
 *  net.minecraft.network.protocol.game.ServerboundTestInstanceBlockActionPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemPacket
 *  net.minecraft.network.protocol.handshake.ClientIntentionPacket
 *  net.minecraft.network.protocol.login.ClientboundCustomQueryPacket
 *  net.minecraft.network.protocol.login.ClientboundHelloPacket
 *  net.minecraft.network.protocol.login.ClientboundLoginCompressionPacket
 *  net.minecraft.network.protocol.login.ClientboundLoginDisconnectPacket
 *  net.minecraft.network.protocol.login.ClientboundLoginFinishedPacket
 *  net.minecraft.network.protocol.login.ServerboundCustomQueryAnswerPacket
 *  net.minecraft.network.protocol.login.ServerboundHelloPacket
 *  net.minecraft.network.protocol.login.ServerboundKeyPacket
 *  net.minecraft.network.protocol.login.ServerboundLoginAcknowledgedPacket
 *  net.minecraft.network.protocol.ping.ClientboundPongResponsePacket
 *  net.minecraft.network.protocol.ping.ServerboundPingRequestPacket
 *  net.minecraft.network.protocol.status.ClientboundStatusResponsePacket
 *  net.minecraft.network.protocol.status.ServerboundStatusRequestPacket
 */
package dev.boze.client.utils;

import com.google.common.collect.Sets;
import dev.boze.client.core.ZkmStringPool;
import it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap;
import java.lang.invoke.CallSite;
import java.util.Map;
import java.util.Set;
import net.minecraft.network.protocol.common.ClientboundClearDialogPacket;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ClientboundCustomReportDetailsPacket;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.common.ClientboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ClientboundResourcePackPopPacket;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.common.ClientboundServerLinksPacket;
import net.minecraft.network.protocol.common.ClientboundShowDialogPacket;
import net.minecraft.network.protocol.common.ClientboundStoreCookiePacket;
import net.minecraft.network.protocol.common.ClientboundTransferPacket;
import net.minecraft.network.protocol.common.ClientboundUpdateTagsPacket;
import net.minecraft.network.protocol.common.ServerboundClientInformationPacket;
import net.minecraft.network.protocol.common.ServerboundCustomClickActionPacket;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.configuration.ClientboundFinishConfigurationPacket;
import net.minecraft.network.protocol.configuration.ClientboundRegistryDataPacket;
import net.minecraft.network.protocol.configuration.ClientboundResetChatPacket;
import net.minecraft.network.protocol.configuration.ClientboundSelectKnownPacks;
import net.minecraft.network.protocol.configuration.ClientboundUpdateEnabledFeaturesPacket;
import net.minecraft.network.protocol.configuration.ServerboundFinishConfigurationPacket;
import net.minecraft.network.protocol.configuration.ServerboundSelectKnownPacks;
import net.minecraft.network.protocol.cookie.ClientboundCookieRequestPacket;
import net.minecraft.network.protocol.cookie.ServerboundCookieResponsePacket;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundAwardStatsPacket;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.network.protocol.game.ClientboundChangeDifficultyPacket;
import net.minecraft.network.protocol.game.ClientboundChunkBatchFinishedPacket;
import net.minecraft.network.protocol.game.ClientboundChunkBatchStartPacket;
import net.minecraft.network.protocol.game.ClientboundChunksBiomesPacket;
import net.minecraft.network.protocol.game.ClientboundClearTitlesPacket;
import net.minecraft.network.protocol.game.ClientboundCommandSuggestionsPacket;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetDataPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundCooldownPacket;
import net.minecraft.network.protocol.game.ClientboundCustomChatCompletionsPacket;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundDebugSamplePacket;
import net.minecraft.network.protocol.game.ClientboundDeleteChatPacket;
import net.minecraft.network.protocol.game.ClientboundDisguisedChatPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityPositionSyncPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundForgetLevelChunkPacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundInitializeBorderPacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundMapItemDataPacket;
import net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket;
import net.minecraft.network.protocol.game.ClientboundMountScreenOpenPacket;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.network.protocol.game.ClientboundMoveMinecartPacket;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ClientboundOpenBookPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundOpenSignEditorPacket;
import net.minecraft.network.protocol.game.ClientboundPlaceGhostRecipePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerChatPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatEndPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatEnterPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerLookAtPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerRotationPacket;
import net.minecraft.network.protocol.game.ClientboundProjectilePowerPacket;
import net.minecraft.network.protocol.game.ClientboundRecipeBookAddPacket;
import net.minecraft.network.protocol.game.ClientboundRecipeBookRemovePacket;
import net.minecraft.network.protocol.game.ClientboundRecipeBookSettingsPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundResetScorePacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundRotateHeadPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSelectAdvancementsTabPacket;
import net.minecraft.network.protocol.game.ClientboundServerDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderCenterPacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderLerpSizePacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderSizePacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderWarningDelayPacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderWarningDistancePacket;
import net.minecraft.network.protocol.game.ClientboundSetCameraPacket;
import net.minecraft.network.protocol.game.ClientboundSetChunkCacheCenterPacket;
import net.minecraft.network.protocol.game.ClientboundSetChunkCacheRadiusPacket;
import net.minecraft.network.protocol.game.ClientboundSetCursorItemPacket;
import net.minecraft.network.protocol.game.ClientboundSetDefaultSpawnPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetDisplayObjectivePacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityLinkPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.network.protocol.game.ClientboundSetExperiencePacket;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;
import net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetObjectivePacket;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import net.minecraft.network.protocol.game.ClientboundSetScorePacket;
import net.minecraft.network.protocol.game.ClientboundSetSimulationDistancePacket;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundStartConfigurationPacket;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import net.minecraft.network.protocol.game.ClientboundTagQueryPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.network.protocol.game.ClientboundTestInstanceBlockStatus;
import net.minecraft.network.protocol.game.ClientboundTickingStatePacket;
import net.minecraft.network.protocol.game.ClientboundTickingStepPacket;
import net.minecraft.network.protocol.game.ClientboundTrackedWaypointPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateAdvancementsPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateAttributesPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateRecipesPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundBlockEntityTagQueryPacket;
import net.minecraft.network.protocol.game.ServerboundChangeDifficultyPacket;
import net.minecraft.network.protocol.game.ServerboundChangeGameModePacket;
import net.minecraft.network.protocol.game.ServerboundChatAckPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.network.protocol.game.ServerboundChatSessionUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundChunkBatchReceivedPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket;
import net.minecraft.network.protocol.game.ServerboundConfigurationAcknowledgedPacket;
import net.minecraft.network.protocol.game.ServerboundContainerButtonClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundContainerSlotStateChangedPacket;
import net.minecraft.network.protocol.game.ServerboundDebugSubscriptionRequestPacket;
import net.minecraft.network.protocol.game.ServerboundEditBookPacket;
import net.minecraft.network.protocol.game.ServerboundEntityTagQueryPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundJigsawGeneratePacket;
import net.minecraft.network.protocol.game.ServerboundLockDifficultyPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPaddleBoatPacket;
import net.minecraft.network.protocol.game.ServerboundPickItemFromBlockPacket;
import net.minecraft.network.protocol.game.ServerboundPickItemFromEntityPacket;
import net.minecraft.network.protocol.game.ServerboundPlaceRecipePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerLoadedPacket;
import net.minecraft.network.protocol.game.ServerboundRecipeBookChangeSettingsPacket;
import net.minecraft.network.protocol.game.ServerboundRecipeBookSeenRecipePacket;
import net.minecraft.network.protocol.game.ServerboundRenameItemPacket;
import net.minecraft.network.protocol.game.ServerboundSeenAdvancementsPacket;
import net.minecraft.network.protocol.game.ServerboundSelectBundleItemPacket;
import net.minecraft.network.protocol.game.ServerboundSelectTradePacket;
import net.minecraft.network.protocol.game.ServerboundSetBeaconPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSetCommandBlockPacket;
import net.minecraft.network.protocol.game.ServerboundSetCommandMinecartPacket;
import net.minecraft.network.protocol.game.ServerboundSetCreativeModeSlotPacket;
import net.minecraft.network.protocol.game.ServerboundSetJigsawBlockPacket;
import net.minecraft.network.protocol.game.ServerboundSetStructureBlockPacket;
import net.minecraft.network.protocol.game.ServerboundSetTestBlockPacket;
import net.minecraft.network.protocol.game.ServerboundSignUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundTeleportToEntityPacket;
import net.minecraft.network.protocol.game.ServerboundTestInstanceBlockActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.handshake.ClientIntentionPacket;
import net.minecraft.network.protocol.login.ClientboundCustomQueryPacket;
import net.minecraft.network.protocol.login.ClientboundHelloPacket;
import net.minecraft.network.protocol.login.ClientboundLoginCompressionPacket;
import net.minecraft.network.protocol.login.ClientboundLoginDisconnectPacket;
import net.minecraft.network.protocol.login.ClientboundLoginFinishedPacket;
import net.minecraft.network.protocol.login.ServerboundCustomQueryAnswerPacket;
import net.minecraft.network.protocol.login.ServerboundHelloPacket;
import net.minecraft.network.protocol.login.ServerboundKeyPacket;
import net.minecraft.network.protocol.login.ServerboundLoginAcknowledgedPacket;
import net.minecraft.network.protocol.ping.ClientboundPongResponsePacket;
import net.minecraft.network.protocol.ping.ServerboundPingRequestPacket;
import net.minecraft.network.protocol.status.ClientboundStatusResponsePacket;
import net.minecraft.network.protocol.status.ServerboundStatusRequestPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TeamS2CPacketPacketHelper {
    private static final Map a;
    private static final Map b;
    private static final Map c;
    private static final Map d;
    public static final Set e;
    private static final long f;

    private static void a(Object[] objectArray) {
        Class clazz = (Class)objectArray[0];
        String string = (String)objectArray[1];
        b.put(clazz, string);
        d.put(string, clazz);
    }

    private static void b(Object[] objectArray) {
        Class clazz = (Class)objectArray[0];
        String string = (String)objectArray[1];
        a.put(clazz, string);
        c.put(string, clazz);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(Class clazz) {
        String string;
        block5: {
            long l = f ^ 0x7245726E2249L;
            String string2 = (String)a.get(clazz);
            CallSite callSite = ZkmStringPool.a("r", (long)4348166697415364723L, (long)l);
            
            string = string2;
            if (callSite == false) return string;
        
            if (string == null) break block5;
            return string2;
        }
        string = (String)b.get(clazz);
        return string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Class a(Object[] objectArray) {
        Class clazz;
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = f ^ l;
            Class clazz2 = (Class)c.get(string);
            CallSite callSite = ZkmStringPool.a("r", (long)-7959949004552667732L, (long)l);
            
            clazz = clazz2;
            if (callSite == false) return clazz;
        
            if (clazz == null) break block5;
            return clazz2;
        }
        clazz = (Class)d.get(string);
        return clazz;
    }

    public static Set a(Object[] objectArray) {
        return a.keySet();
    }

    public static Set b(Object[] objectArray) {
        return b.keySet();
    }

    static {
        f = 89603812366897L;
        a = new Object2ReferenceOpenHashMap();
        b = new Object2ReferenceOpenHashMap();
        c = new Object2ReferenceOpenHashMap();
        d = new Object2ReferenceOpenHashMap();
        e = Sets.union((Set)TeamS2CPacketPacketHelper.b(new Object[0]), (Set)TeamS2CPacketPacketHelper.a(new Object[0]));
        Object[] objectArray = new Object[2];
        objectArray[1] = "AcknowledgeChunksC2SPacket";
        objectArray[0] = ServerboundChunkBatchReceivedPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "AcknowledgeReconfigurationC2SPacket";
        objectArray2[0] = ServerboundConfigurationAcknowledgedPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "AdvancementTabC2SPacket";
        objectArray3[0] = ServerboundSeenAdvancementsPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = "BoatPaddleStateC2SPacket";
        objectArray4[0] = ServerboundPaddleBoatPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "BookUpdateC2SPacket";
        objectArray5[0] = ServerboundEditBookPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = "BundleItemSelectedC2SPacket";
        objectArray6[0] = ServerboundSelectBundleItemPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray6);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = "ButtonClickC2SPacket";
        objectArray7[0] = ServerboundContainerButtonClickPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray7);
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = "ChangeGameModeC2SPacket";
        objectArray8[0] = ServerboundChangeGameModePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray8);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = "ChatCommandSignedC2SPacket";
        objectArray9[0] = ServerboundChatCommandSignedPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray9);
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = "ChatMessageC2SPacket";
        objectArray10[0] = ServerboundChatPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray10);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = "ClickSlotC2SPacket";
        objectArray11[0] = ServerboundContainerClickPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray11);
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = "ClientCommandC2SPacket";
        objectArray12[0] = ServerboundPlayerCommandPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray12);
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = "ClientOptionsC2SPacket";
        objectArray13[0] = ServerboundClientInformationPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray13);
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = "ClientStatusC2SPacket";
        objectArray14[0] = ServerboundClientCommandPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray14);
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = "ClientTickEndC2SPacket";
        objectArray15[0] = ServerboundClientTickEndPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray15);
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = "CloseHandledScreenC2SPacket";
        objectArray16[0] = ServerboundContainerClosePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray16);
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = "CommandExecutionC2SPacket";
        objectArray17[0] = ServerboundChatCommandPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray17);
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "CommonPongC2SPacket";
        objectArray18[0] = ServerboundPongPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray18);
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = "CookieResponseC2SPacket";
        objectArray19[0] = ServerboundCookieResponsePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray19);
        Object[] objectArray20 = new Object[2];
        objectArray20[1] = "CraftRequestC2SPacket";
        objectArray20[0] = ServerboundPlaceRecipePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray20);
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = "CreativeInventoryActionC2SPacket";
        objectArray21[0] = ServerboundSetCreativeModeSlotPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray21);
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = "CustomClickActionC2SPacket";
        objectArray22[0] = ServerboundCustomClickActionPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray22);
        Object[] objectArray23 = new Object[2];
        objectArray23[1] = "CustomPayloadC2SPacket";
        objectArray23[0] = ServerboundCustomPayloadPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray23);
        Object[] objectArray24 = new Object[2];
        objectArray24[1] = "DebugSampleSubscriptionC2SPacket";
        objectArray24[0] = ServerboundDebugSubscriptionRequestPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray24);
        Object[] objectArray25 = new Object[2];
        objectArray25[1] = "EnterConfigurationC2SPacket";
        objectArray25[0] = ServerboundLoginAcknowledgedPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray25);
        Object[] objectArray26 = new Object[2];
        objectArray26[1] = "HandSwingC2SPacket";
        objectArray26[0] = ServerboundSwingPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray26);
        Object[] objectArray27 = new Object[2];
        objectArray27[1] = "HandshakeC2SPacket";
        objectArray27[0] = ClientIntentionPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray27);
        Object[] objectArray28 = new Object[2];
        objectArray28[1] = "JigsawGeneratingC2SPacket";
        objectArray28[0] = ServerboundJigsawGeneratePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray28);
        Object[] objectArray29 = new Object[2];
        objectArray29[1] = "KeepAliveC2SPacket";
        objectArray29[0] = ServerboundKeepAlivePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray29);
        Object[] objectArray30 = new Object[2];
        objectArray30[1] = "LoginHelloC2SPacket";
        objectArray30[0] = ServerboundHelloPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray30);
        Object[] objectArray31 = new Object[2];
        objectArray31[1] = "LoginKeyC2SPacket";
        objectArray31[0] = ServerboundKeyPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray31);
        Object[] objectArray32 = new Object[2];
        objectArray32[1] = "LoginQueryResponseC2SPacket";
        objectArray32[0] = ServerboundCustomQueryAnswerPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray32);
        Object[] objectArray33 = new Object[2];
        objectArray33[1] = "MessageAcknowledgmentC2SPacket";
        objectArray33[0] = ServerboundChatAckPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray33);
        Object[] objectArray34 = new Object[2];
        objectArray34[1] = "PickItemFromBlockC2SPacket";
        objectArray34[0] = ServerboundPickItemFromBlockPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray34);
        Object[] objectArray35 = new Object[2];
        objectArray35[1] = "PickItemFromEntityC2SPacket";
        objectArray35[0] = ServerboundPickItemFromEntityPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray35);
        Object[] objectArray36 = new Object[2];
        objectArray36[1] = "PlayerActionC2SPacket";
        objectArray36[0] = ServerboundPlayerActionPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray36);
        Object[] objectArray37 = new Object[2];
        objectArray37[1] = "PlayerInputC2SPacket";
        objectArray37[0] = ServerboundPlayerInputPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray37);
        Object[] objectArray38 = new Object[2];
        objectArray38[1] = "PlayerInteractBlockC2SPacket";
        objectArray38[0] = ServerboundUseItemOnPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray38);
        Object[] objectArray39 = new Object[2];
        objectArray39[1] = "PlayerInteractEntityC2SPacket";
        objectArray39[0] = ServerboundInteractPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray39);
        Object[] objectArray40 = new Object[2];
        objectArray40[1] = "PlayerInteractItemC2SPacket";
        objectArray40[0] = ServerboundUseItemPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray40);
        Object[] objectArray41 = new Object[2];
        objectArray41[1] = "PlayerLoadedC2SPacket";
        objectArray41[0] = ServerboundPlayerLoadedPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray41);
        Object[] objectArray42 = new Object[2];
        objectArray42[1] = "PlayerMoveC2SPacket";
        objectArray42[0] = ServerboundMovePlayerPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray42);
        Object[] objectArray43 = new Object[2];
        objectArray43[1] = "PlayerMoveC2SPacket.Full";
        objectArray43[0] = ServerboundMovePlayerPacket.PosRot.class;
        TeamS2CPacketPacketHelper.a(objectArray43);
        Object[] objectArray44 = new Object[2];
        objectArray44[1] = "PlayerMoveC2SPacket.LookAndOnGround";
        objectArray44[0] = ServerboundMovePlayerPacket.Rot.class;
        TeamS2CPacketPacketHelper.a(objectArray44);
        Object[] objectArray45 = new Object[2];
        objectArray45[1] = "PlayerMoveC2SPacket.OnGroundOnly";
        objectArray45[0] = ServerboundMovePlayerPacket.StatusOnly.class;
        TeamS2CPacketPacketHelper.a(objectArray45);
        Object[] objectArray46 = new Object[2];
        objectArray46[1] = "PlayerMoveC2SPacket.PositionAndOnGround";
        objectArray46[0] = ServerboundMovePlayerPacket.Pos.class;
        TeamS2CPacketPacketHelper.a(objectArray46);
        Object[] objectArray47 = new Object[2];
        objectArray47[1] = "PlayerSessionC2SPacket";
        objectArray47[0] = ServerboundChatSessionUpdatePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray47);
        Object[] objectArray48 = new Object[2];
        objectArray48[1] = "QueryBlockNbtC2SPacket";
        objectArray48[0] = ServerboundBlockEntityTagQueryPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray48);
        Object[] objectArray49 = new Object[2];
        objectArray49[1] = "QueryEntityNbtC2SPacket";
        objectArray49[0] = ServerboundEntityTagQueryPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray49);
        Object[] objectArray50 = new Object[2];
        objectArray50[1] = "QueryPingC2SPacket";
        objectArray50[0] = ServerboundPingRequestPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray50);
        Object[] objectArray51 = new Object[2];
        objectArray51[1] = "QueryRequestC2SPacket";
        objectArray51[0] = ServerboundStatusRequestPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray51);
        Object[] objectArray52 = new Object[2];
        objectArray52[1] = "ReadyC2SPacket";
        objectArray52[0] = ServerboundFinishConfigurationPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray52);
        Object[] objectArray53 = new Object[2];
        objectArray53[1] = "RecipeBookDataC2SPacket";
        objectArray53[0] = ServerboundRecipeBookSeenRecipePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray53);
        Object[] objectArray54 = new Object[2];
        objectArray54[1] = "RecipeCategoryOptionsC2SPacket";
        objectArray54[0] = ServerboundRecipeBookChangeSettingsPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray54);
        Object[] objectArray55 = new Object[2];
        objectArray55[1] = "RenameItemC2SPacket";
        objectArray55[0] = ServerboundRenameItemPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray55);
        Object[] objectArray56 = new Object[2];
        objectArray56[1] = "RequestCommandCompletionsC2SPacket";
        objectArray56[0] = ServerboundCommandSuggestionPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray56);
        Object[] objectArray57 = new Object[2];
        objectArray57[1] = "ResourcePackStatusC2SPacket";
        objectArray57[0] = ServerboundResourcePackPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray57);
        Object[] objectArray58 = new Object[2];
        objectArray58[1] = "SelectKnownPacksC2SPacket";
        objectArray58[0] = ServerboundSelectKnownPacks.class;
        TeamS2CPacketPacketHelper.a(objectArray58);
        Object[] objectArray59 = new Object[2];
        objectArray59[1] = "SelectMerchantTradeC2SPacket";
        objectArray59[0] = ServerboundSelectTradePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray59);
        Object[] objectArray60 = new Object[2];
        objectArray60[1] = "SetTestBlockC2SPacket";
        objectArray60[0] = ServerboundSetTestBlockPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray60);
        Object[] objectArray61 = new Object[2];
        objectArray61[1] = "SlotChangedStateC2SPacket";
        objectArray61[0] = ServerboundContainerSlotStateChangedPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray61);
        Object[] objectArray62 = new Object[2];
        objectArray62[1] = "SpectatorTeleportC2SPacket";
        objectArray62[0] = ServerboundTeleportToEntityPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray62);
        Object[] objectArray63 = new Object[2];
        objectArray63[1] = "TeleportConfirmC2SPacket";
        objectArray63[0] = ServerboundAcceptTeleportationPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray63);
        Object[] objectArray64 = new Object[2];
        objectArray64[1] = "TestInstanceBlockActionC2SPacket";
        objectArray64[0] = ServerboundTestInstanceBlockActionPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray64);
        Object[] objectArray65 = new Object[2];
        objectArray65[1] = "UpdateBeaconC2SPacket";
        objectArray65[0] = ServerboundSetBeaconPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray65);
        Object[] objectArray66 = new Object[2];
        objectArray66[1] = "UpdateCommandBlockC2SPacket";
        objectArray66[0] = ServerboundSetCommandBlockPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray66);
        Object[] objectArray67 = new Object[2];
        objectArray67[1] = "UpdateCommandBlockMinecartC2SPacket";
        objectArray67[0] = ServerboundSetCommandMinecartPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray67);
        Object[] objectArray68 = new Object[2];
        objectArray68[1] = "UpdateDifficultyC2SPacket";
        objectArray68[0] = ServerboundChangeDifficultyPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray68);
        Object[] objectArray69 = new Object[2];
        objectArray69[1] = "UpdateDifficultyLockC2SPacket";
        objectArray69[0] = ServerboundLockDifficultyPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray69);
        Object[] objectArray70 = new Object[2];
        objectArray70[1] = "UpdateJigsawC2SPacket";
        objectArray70[0] = ServerboundSetJigsawBlockPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray70);
        Object[] objectArray71 = new Object[2];
        objectArray71[1] = "UpdatePlayerAbilitiesC2SPacket";
        objectArray71[0] = ServerboundPlayerAbilitiesPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray71);
        Object[] objectArray72 = new Object[2];
        objectArray72[1] = "UpdateSelectedSlotC2SPacket";
        objectArray72[0] = ServerboundSetCarriedItemPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray72);
        Object[] objectArray73 = new Object[2];
        objectArray73[1] = "UpdateSignC2SPacket";
        objectArray73[0] = ServerboundSignUpdatePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray73);
        Object[] objectArray74 = new Object[2];
        objectArray74[1] = "UpdateStructureBlockC2SPacket";
        objectArray74[0] = ServerboundSetStructureBlockPacket.class;
        TeamS2CPacketPacketHelper.a(objectArray74);
        Object[] objectArray75 = new Object[2];
        objectArray75[1] = "VehicleMoveC2SPacket";
        objectArray75[0] = ServerboundMoveVehiclePacket.class;
        TeamS2CPacketPacketHelper.a(objectArray75);
        Object[] objectArray76 = new Object[2];
        objectArray76[1] = "AdvancementUpdateS2CPacket";
        objectArray76[0] = ClientboundUpdateAdvancementsPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray76);
        Object[] objectArray77 = new Object[2];
        objectArray77[1] = "BlockBreakingProgressS2CPacket";
        objectArray77[0] = ClientboundBlockDestructionPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray77);
        Object[] objectArray78 = new Object[2];
        objectArray78[1] = "BlockEntityUpdateS2CPacket";
        objectArray78[0] = ClientboundBlockEntityDataPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray78);
        Object[] objectArray79 = new Object[2];
        objectArray79[1] = "BlockEventS2CPacket";
        objectArray79[0] = ClientboundBlockEventPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray79);
        Object[] objectArray80 = new Object[2];
        objectArray80[1] = "BlockUpdateS2CPacket";
        objectArray80[0] = ClientboundBlockUpdatePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray80);
        Object[] objectArray81 = new Object[2];
        objectArray81[1] = "BossBarS2CPacket";
        objectArray81[0] = ClientboundBossEventPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray81);
        Object[] objectArray82 = new Object[2];
        objectArray82[1] = "ChatMessageS2CPacket";
        objectArray82[0] = ClientboundPlayerChatPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray82);
        Object[] objectArray83 = new Object[2];
        objectArray83[1] = "ChatSuggestionsS2CPacket";
        objectArray83[0] = ClientboundCustomChatCompletionsPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray83);
        Object[] objectArray84 = new Object[2];
        objectArray84[1] = "ChunkBiomeDataS2CPacket";
        objectArray84[0] = ClientboundChunksBiomesPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray84);
        Object[] objectArray85 = new Object[2];
        objectArray85[1] = "ChunkDataS2CPacket";
        objectArray85[0] = ClientboundLevelChunkWithLightPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray85);
        Object[] objectArray86 = new Object[2];
        objectArray86[1] = "ChunkDeltaUpdateS2CPacket";
        objectArray86[0] = ClientboundSectionBlocksUpdatePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray86);
        Object[] objectArray87 = new Object[2];
        objectArray87[1] = "ChunkLoadDistanceS2CPacket";
        objectArray87[0] = ClientboundSetChunkCacheRadiusPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray87);
        Object[] objectArray88 = new Object[2];
        objectArray88[1] = "ChunkRenderDistanceCenterS2CPacket";
        objectArray88[0] = ClientboundSetChunkCacheCenterPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray88);
        Object[] objectArray89 = new Object[2];
        objectArray89[1] = "ChunkSentS2CPacket";
        objectArray89[0] = ClientboundChunkBatchFinishedPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray89);
        Object[] objectArray90 = new Object[2];
        objectArray90[1] = "ClearDialogS2CPacket";
        objectArray90[0] = ClientboundClearDialogPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray90);
        Object[] objectArray91 = new Object[2];
        objectArray91[1] = "ClearTitleS2CPacket";
        objectArray91[0] = ClientboundClearTitlesPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray91);
        Object[] objectArray92 = new Object[2];
        objectArray92[1] = "CloseScreenS2CPacket";
        objectArray92[0] = ClientboundContainerClosePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray92);
        Object[] objectArray93 = new Object[2];
        objectArray93[1] = "CommandSuggestionsS2CPacket";
        objectArray93[0] = ClientboundCommandSuggestionsPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray93);
        Object[] objectArray94 = new Object[2];
        objectArray94[1] = "CommandTreeS2CPacket";
        objectArray94[0] = ClientboundCommandsPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray94);
        Object[] objectArray95 = new Object[2];
        objectArray95[1] = "CommonPingS2CPacket";
        objectArray95[0] = ClientboundPingPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray95);
        Object[] objectArray96 = new Object[2];
        objectArray96[1] = "CookieRequestS2CPacket";
        objectArray96[0] = ClientboundCookieRequestPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray96);
        Object[] objectArray97 = new Object[2];
        objectArray97[1] = "CooldownUpdateS2CPacket";
        objectArray97[0] = ClientboundCooldownPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray97);
        Object[] objectArray98 = new Object[2];
        objectArray98[1] = "CraftFailedResponseS2CPacket";
        objectArray98[0] = ClientboundPlaceGhostRecipePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray98);
        Object[] objectArray99 = new Object[2];
        objectArray99[1] = "CustomPayloadS2CPacket";
        objectArray99[0] = ClientboundCustomPayloadPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray99);
        Object[] objectArray100 = new Object[2];
        objectArray100[1] = "CustomReportDetailsS2CPacket";
        objectArray100[0] = ClientboundCustomReportDetailsPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray100);
        Object[] objectArray101 = new Object[2];
        objectArray101[1] = "DamageTiltS2CPacket";
        objectArray101[0] = ClientboundHurtAnimationPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray101);
        Object[] objectArray102 = new Object[2];
        objectArray102[1] = "DeathMessageS2CPacket";
        objectArray102[0] = ClientboundPlayerCombatKillPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray102);
        Object[] objectArray103 = new Object[2];
        objectArray103[1] = "DebugSampleS2CPacket";
        objectArray103[0] = ClientboundDebugSamplePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray103);
        Object[] objectArray104 = new Object[2];
        objectArray104[1] = "DifficultyS2CPacket";
        objectArray104[0] = ClientboundChangeDifficultyPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray104);
        Object[] objectArray105 = new Object[2];
        objectArray105[1] = "DisconnectS2CPacket";
        objectArray105[0] = ClientboundDisconnectPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray105);
        Object[] objectArray106 = new Object[2];
        objectArray106[1] = "DynamicRegistriesS2CPacket";
        objectArray106[0] = ClientboundRegistryDataPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray106);
        Object[] objectArray107 = new Object[2];
        objectArray107[1] = "EndCombatS2CPacket";
        objectArray107[0] = ClientboundPlayerCombatEndPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray107);
        Object[] objectArray108 = new Object[2];
        objectArray108[1] = "EnterCombatS2CPacket";
        objectArray108[0] = ClientboundPlayerCombatEnterPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray108);
        Object[] objectArray109 = new Object[2];
        objectArray109[1] = "EnterReconfigurationS2CPacket";
        objectArray109[0] = ClientboundStartConfigurationPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray109);
        Object[] objectArray110 = new Object[2];
        objectArray110[1] = "EntitiesDestroyS2CPacket";
        objectArray110[0] = ClientboundRemoveEntitiesPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray110);
        Object[] objectArray111 = new Object[2];
        objectArray111[1] = "EntityAnimationS2CPacket";
        objectArray111[0] = ClientboundAnimatePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray111);
        Object[] objectArray112 = new Object[2];
        objectArray112[1] = "EntityAttachS2CPacket";
        objectArray112[0] = ClientboundSetEntityLinkPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray112);
        Object[] objectArray113 = new Object[2];
        objectArray113[1] = "EntityAttributesS2CPacket";
        objectArray113[0] = ClientboundUpdateAttributesPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray113);
        Object[] objectArray114 = new Object[2];
        objectArray114[1] = "EntityDamageS2CPacket";
        objectArray114[0] = ClientboundDamageEventPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray114);
        Object[] objectArray115 = new Object[2];
        objectArray115[1] = "EntityEquipmentUpdateS2CPacket";
        objectArray115[0] = ClientboundSetEquipmentPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray115);
        Object[] objectArray116 = new Object[2];
        objectArray116[1] = "EntityPassengersSetS2CPacket";
        objectArray116[0] = ClientboundSetPassengersPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray116);
        Object[] objectArray117 = new Object[2];
        objectArray117[1] = "EntityPositionS2CPacket";
        objectArray117[0] = ClientboundTeleportEntityPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray117);
        Object[] objectArray118 = new Object[2];
        objectArray118[1] = "EntityPositionSyncS2CPacket";
        objectArray118[0] = ClientboundEntityPositionSyncPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray118);
        Object[] objectArray119 = new Object[2];
        objectArray119[1] = "EntityS2CPacket";
        objectArray119[0] = ClientboundMoveEntityPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray119);
        Object[] objectArray120 = new Object[2];
        objectArray120[1] = "EntityS2CPacket.MoveRelative";
        objectArray120[0] = ClientboundMoveEntityPacket.Pos.class;
        TeamS2CPacketPacketHelper.b(objectArray120);
        Object[] objectArray121 = new Object[2];
        objectArray121[1] = "EntityS2CPacket.Rotate";
        objectArray121[0] = ClientboundMoveEntityPacket.Rot.class;
        TeamS2CPacketPacketHelper.b(objectArray121);
        Object[] objectArray122 = new Object[2];
        objectArray122[1] = "EntityS2CPacket.RotateAndMoveRelative";
        objectArray122[0] = ClientboundMoveEntityPacket.PosRot.class;
        TeamS2CPacketPacketHelper.b(objectArray122);
        Object[] objectArray123 = new Object[2];
        objectArray123[1] = "EntitySetHeadYawS2CPacket";
        objectArray123[0] = ClientboundRotateHeadPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray123);
        Object[] objectArray124 = new Object[2];
        objectArray124[1] = "EntitySpawnS2CPacket";
        objectArray124[0] = ClientboundAddEntityPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray124);
        Object[] objectArray125 = new Object[2];
        objectArray125[1] = "EntityStatusEffectS2CPacket";
        objectArray125[0] = ClientboundUpdateMobEffectPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray125);
        Object[] objectArray126 = new Object[2];
        objectArray126[1] = "EntityStatusS2CPacket";
        objectArray126[0] = ClientboundEntityEventPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray126);
        Object[] objectArray127 = new Object[2];
        objectArray127[1] = "EntityTrackerUpdateS2CPacket";
        objectArray127[0] = ClientboundSetEntityDataPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray127);
        Object[] objectArray128 = new Object[2];
        objectArray128[1] = "EntityVelocityUpdateS2CPacket";
        objectArray128[0] = ClientboundSetEntityMotionPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray128);
        Object[] objectArray129 = new Object[2];
        objectArray129[1] = "ExperienceBarUpdateS2CPacket";
        objectArray129[0] = ClientboundSetExperiencePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray129);
        Object[] objectArray130 = new Object[2];
        objectArray130[1] = "ExplosionS2CPacket";
        objectArray130[0] = ClientboundExplodePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray130);
        Object[] objectArray131 = new Object[2];
        objectArray131[1] = "FeaturesS2CPacket";
        objectArray131[0] = ClientboundUpdateEnabledFeaturesPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray131);
        Object[] objectArray132 = new Object[2];
        objectArray132[1] = "GameJoinS2CPacket";
        objectArray132[0] = ClientboundLoginPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray132);
        Object[] objectArray133 = new Object[2];
        objectArray133[1] = "GameMessageS2CPacket";
        objectArray133[0] = ClientboundSystemChatPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray133);
        Object[] objectArray134 = new Object[2];
        objectArray134[1] = "GameStateChangeS2CPacket";
        objectArray134[0] = ClientboundGameEventPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray134);
        Object[] objectArray135 = new Object[2];
        objectArray135[1] = "HealthUpdateS2CPacket";
        objectArray135[0] = ClientboundSetHealthPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray135);
        Object[] objectArray136 = new Object[2];
        objectArray136[1] = "InventoryS2CPacket";
        objectArray136[0] = ClientboundContainerSetContentPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray136);
        Object[] objectArray137 = new Object[2];
        objectArray137[1] = "ItemPickupAnimationS2CPacket";
        objectArray137[0] = ClientboundTakeItemEntityPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray137);
        Object[] objectArray138 = new Object[2];
        objectArray138[1] = "KeepAliveS2CPacket";
        objectArray138[0] = ClientboundKeepAlivePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray138);
        Object[] objectArray139 = new Object[2];
        objectArray139[1] = "LightUpdateS2CPacket";
        objectArray139[0] = ClientboundLightUpdatePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray139);
        Object[] objectArray140 = new Object[2];
        objectArray140[1] = "LoginCompressionS2CPacket";
        objectArray140[0] = ClientboundLoginCompressionPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray140);
        Object[] objectArray141 = new Object[2];
        objectArray141[1] = "LoginDisconnectS2CPacket";
        objectArray141[0] = ClientboundLoginDisconnectPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray141);
        Object[] objectArray142 = new Object[2];
        objectArray142[1] = "LoginHelloS2CPacket";
        objectArray142[0] = ClientboundHelloPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray142);
        Object[] objectArray143 = new Object[2];
        objectArray143[1] = "LoginQueryRequestS2CPacket";
        objectArray143[0] = ClientboundCustomQueryPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray143);
        Object[] objectArray144 = new Object[2];
        objectArray144[1] = "LoginSuccessS2CPacket";
        objectArray144[0] = ClientboundLoginFinishedPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray144);
        Object[] objectArray145 = new Object[2];
        objectArray145[1] = "LookAtS2CPacket";
        objectArray145[0] = ClientboundPlayerLookAtPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray145);
        Object[] objectArray146 = new Object[2];
        objectArray146[1] = "MapUpdateS2CPacket";
        objectArray146[0] = ClientboundMapItemDataPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray146);
        Object[] objectArray147 = new Object[2];
        objectArray147[1] = "MoveMinecartAlongTrackS2CPacket";
        objectArray147[0] = ClientboundMoveMinecartPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray147);
        Object[] objectArray148 = new Object[2];
        objectArray148[1] = "NbtQueryResponseS2CPacket";
        objectArray148[0] = ClientboundTagQueryPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray148);
        Object[] objectArray149 = new Object[2];
        objectArray149[1] = "OpenMountScreenS2CPacket";
        objectArray149[0] = ClientboundMountScreenOpenPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray149);
        Object[] objectArray150 = new Object[2];
        objectArray150[1] = "OpenScreenS2CPacket";
        objectArray150[0] = ClientboundOpenScreenPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray150);
        Object[] objectArray151 = new Object[2];
        objectArray151[1] = "OpenWrittenBookS2CPacket";
        objectArray151[0] = ClientboundOpenBookPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray151);
        Object[] objectArray152 = new Object[2];
        objectArray152[1] = "OverlayMessageS2CPacket";
        objectArray152[0] = ClientboundSetActionBarTextPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray152);
        Object[] objectArray153 = new Object[2];
        objectArray153[1] = "ParticleS2CPacket";
        objectArray153[0] = ClientboundLevelParticlesPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray153);
        Object[] objectArray154 = new Object[2];
        objectArray154[1] = "PingResultS2CPacket";
        objectArray154[0] = ClientboundPongResponsePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray154);
        Object[] objectArray155 = new Object[2];
        objectArray155[1] = "PlaySoundFromEntityS2CPacket";
        objectArray155[0] = ClientboundSoundEntityPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray155);
        Object[] objectArray156 = new Object[2];
        objectArray156[1] = "PlaySoundS2CPacket";
        objectArray156[0] = ClientboundSoundPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray156);
        Object[] objectArray157 = new Object[2];
        objectArray157[1] = "PlayerAbilitiesS2CPacket";
        objectArray157[0] = ClientboundPlayerAbilitiesPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray157);
        Object[] objectArray158 = new Object[2];
        objectArray158[1] = "PlayerActionResponseS2CPacket";
        objectArray158[0] = ClientboundBlockChangedAckPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray158);
        Object[] objectArray159 = new Object[2];
        objectArray159[1] = "PlayerListHeaderS2CPacket";
        objectArray159[0] = ClientboundTabListPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray159);
        Object[] objectArray160 = new Object[2];
        objectArray160[1] = "PlayerListS2CPacket";
        objectArray160[0] = ClientboundPlayerInfoUpdatePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray160);
        Object[] objectArray161 = new Object[2];
        objectArray161[1] = "PlayerPositionLookS2CPacket";
        objectArray161[0] = ClientboundPlayerPositionPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray161);
        Object[] objectArray162 = new Object[2];
        objectArray162[1] = "PlayerRemoveS2CPacket";
        objectArray162[0] = ClientboundPlayerInfoRemovePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray162);
        Object[] objectArray163 = new Object[2];
        objectArray163[1] = "PlayerRespawnS2CPacket";
        objectArray163[0] = ClientboundRespawnPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray163);
        Object[] objectArray164 = new Object[2];
        objectArray164[1] = "PlayerRotationS2CPacket";
        objectArray164[0] = ClientboundPlayerRotationPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray164);
        Object[] objectArray165 = new Object[2];
        objectArray165[1] = "PlayerSpawnPositionS2CPacket";
        objectArray165[0] = ClientboundSetDefaultSpawnPositionPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray165);
        Object[] objectArray166 = new Object[2];
        objectArray166[1] = "ProfilelessChatMessageS2CPacket";
        objectArray166[0] = ClientboundDisguisedChatPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray166);
        Object[] objectArray167 = new Object[2];
        objectArray167[1] = "ProjectilePowerS2CPacket";
        objectArray167[0] = ClientboundProjectilePowerPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray167);
        Object[] objectArray168 = new Object[2];
        objectArray168[1] = "QueryResponseS2CPacket";
        objectArray168[0] = ClientboundStatusResponsePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray168);
        Object[] objectArray169 = new Object[2];
        objectArray169[1] = "ReadyS2CPacket";
        objectArray169[0] = ClientboundFinishConfigurationPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray169);
        Object[] objectArray170 = new Object[2];
        objectArray170[1] = "RecipeBookAddS2CPacket";
        objectArray170[0] = ClientboundRecipeBookAddPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray170);
        Object[] objectArray171 = new Object[2];
        objectArray171[1] = "RecipeBookRemoveS2CPacket";
        objectArray171[0] = ClientboundRecipeBookRemovePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray171);
        Object[] objectArray172 = new Object[2];
        objectArray172[1] = "RecipeBookSettingsS2CPacket";
        objectArray172[0] = ClientboundRecipeBookSettingsPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray172);
        Object[] objectArray173 = new Object[2];
        objectArray173[1] = "RemoveEntityStatusEffectS2CPacket";
        objectArray173[0] = ClientboundRemoveMobEffectPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray173);
        Object[] objectArray174 = new Object[2];
        objectArray174[1] = "RemoveMessageS2CPacket";
        objectArray174[0] = ClientboundDeleteChatPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray174);
        Object[] objectArray175 = new Object[2];
        objectArray175[1] = "ResetChatS2CPacket";
        objectArray175[0] = ClientboundResetChatPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray175);
        Object[] objectArray176 = new Object[2];
        objectArray176[1] = "ResourcePackRemoveS2CPacket";
        objectArray176[0] = ClientboundResourcePackPopPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray176);
        Object[] objectArray177 = new Object[2];
        objectArray177[1] = "ResourcePackSendS2CPacket";
        objectArray177[0] = ClientboundResourcePackPushPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray177);
        Object[] objectArray178 = new Object[2];
        objectArray178[1] = "ScoreboardDisplayS2CPacket";
        objectArray178[0] = ClientboundSetDisplayObjectivePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray178);
        Object[] objectArray179 = new Object[2];
        objectArray179[1] = "ScoreboardObjectiveUpdateS2CPacket";
        objectArray179[0] = ClientboundSetObjectivePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray179);
        Object[] objectArray180 = new Object[2];
        objectArray180[1] = "ScoreboardScoreResetS2CPacket";
        objectArray180[0] = ClientboundResetScorePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray180);
        Object[] objectArray181 = new Object[2];
        objectArray181[1] = "ScoreboardScoreUpdateS2CPacket";
        objectArray181[0] = ClientboundSetScorePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray181);
        Object[] objectArray182 = new Object[2];
        objectArray182[1] = "ScreenHandlerPropertyUpdateS2CPacket";
        objectArray182[0] = ClientboundContainerSetDataPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray182);
        Object[] objectArray183 = new Object[2];
        objectArray183[1] = "ScreenHandlerSlotUpdateS2CPacket";
        objectArray183[0] = ClientboundContainerSetSlotPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray183);
        Object[] objectArray184 = new Object[2];
        objectArray184[1] = "SelectAdvancementTabS2CPacket";
        objectArray184[0] = ClientboundSelectAdvancementsTabPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray184);
        Object[] objectArray185 = new Object[2];
        objectArray185[1] = "SelectKnownPacksS2CPacket";
        objectArray185[0] = ClientboundSelectKnownPacks.class;
        TeamS2CPacketPacketHelper.b(objectArray185);
        Object[] objectArray186 = new Object[2];
        objectArray186[1] = "ServerLinksS2CPacket";
        objectArray186[0] = ClientboundServerLinksPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray186);
        Object[] objectArray187 = new Object[2];
        objectArray187[1] = "ServerMetadataS2CPacket";
        objectArray187[0] = ClientboundServerDataPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray187);
        Object[] objectArray188 = new Object[2];
        objectArray188[1] = "ServerTransferS2CPacket";
        objectArray188[0] = ClientboundTransferPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray188);
        Object[] objectArray189 = new Object[2];
        objectArray189[1] = "SetCameraEntityS2CPacket";
        objectArray189[0] = ClientboundSetCameraPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray189);
        Object[] objectArray190 = new Object[2];
        objectArray190[1] = "SetCursorItemS2CPacket";
        objectArray190[0] = ClientboundSetCursorItemPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray190);
        Object[] objectArray191 = new Object[2];
        objectArray191[1] = "SetPlayerInventoryS2CPacket";
        objectArray191[0] = ClientboundSetPlayerInventoryPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray191);
        Object[] objectArray192 = new Object[2];
        objectArray192[1] = "SetTradeOffersS2CPacket";
        objectArray192[0] = ClientboundMerchantOffersPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray192);
        Object[] objectArray193 = new Object[2];
        objectArray193[1] = "ShowDialogS2CPacket";
        objectArray193[0] = ClientboundShowDialogPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray193);
        Object[] objectArray194 = new Object[2];
        objectArray194[1] = "SignEditorOpenS2CPacket";
        objectArray194[0] = ClientboundOpenSignEditorPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray194);
        Object[] objectArray195 = new Object[2];
        objectArray195[1] = "SimulationDistanceS2CPacket";
        objectArray195[0] = ClientboundSetSimulationDistancePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray195);
        Object[] objectArray196 = new Object[2];
        objectArray196[1] = "StartChunkSendS2CPacket";
        objectArray196[0] = ClientboundChunkBatchStartPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray196);
        Object[] objectArray197 = new Object[2];
        objectArray197[1] = "StatisticsS2CPacket";
        objectArray197[0] = ClientboundAwardStatsPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray197);
        Object[] objectArray198 = new Object[2];
        objectArray198[1] = "StopSoundS2CPacket";
        objectArray198[0] = ClientboundStopSoundPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray198);
        Object[] objectArray199 = new Object[2];
        objectArray199[1] = "StoreCookieS2CPacket";
        objectArray199[0] = ClientboundStoreCookiePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray199);
        Object[] objectArray200 = new Object[2];
        objectArray200[1] = "SubtitleS2CPacket";
        objectArray200[0] = ClientboundSetSubtitleTextPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray200);
        Object[] objectArray201 = new Object[2];
        objectArray201[1] = "SynchronizeRecipesS2CPacket";
        objectArray201[0] = ClientboundUpdateRecipesPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray201);
        Object[] objectArray202 = new Object[2];
        objectArray202[1] = "SynchronizeTagsS2CPacket";
        objectArray202[0] = ClientboundUpdateTagsPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray202);
        Object[] objectArray203 = new Object[2];
        objectArray203[1] = "TeamS2CPacket";
        objectArray203[0] = ClientboundSetPlayerTeamPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray203);
        Object[] objectArray204 = new Object[2];
        objectArray204[1] = "TestInstanceBlockStatusS2CPacket";
        objectArray204[0] = ClientboundTestInstanceBlockStatus.class;
        TeamS2CPacketPacketHelper.b(objectArray204);
        Object[] objectArray205 = new Object[2];
        objectArray205[1] = "TickStepS2CPacket";
        objectArray205[0] = ClientboundTickingStepPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray205);
        Object[] objectArray206 = new Object[2];
        objectArray206[1] = "TitleFadeS2CPacket";
        objectArray206[0] = ClientboundSetTitlesAnimationPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray206);
        Object[] objectArray207 = new Object[2];
        objectArray207[1] = "TitleS2CPacket";
        objectArray207[0] = ClientboundSetTitleTextPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray207);
        Object[] objectArray208 = new Object[2];
        objectArray208[1] = "UnloadChunkS2CPacket";
        objectArray208[0] = ClientboundForgetLevelChunkPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray208);
        Object[] objectArray209 = new Object[2];
        objectArray209[1] = "UpdateSelectedSlotS2CPacket";
        objectArray209[0] = ClientboundSetHeldSlotPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray209);
        Object[] objectArray210 = new Object[2];
        objectArray210[1] = "UpdateTickRateS2CPacket";
        objectArray210[0] = ClientboundTickingStatePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray210);
        Object[] objectArray211 = new Object[2];
        objectArray211[1] = "VehicleMoveS2CPacket";
        objectArray211[0] = ClientboundMoveVehiclePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray211);
        Object[] objectArray212 = new Object[2];
        objectArray212[1] = "WaypointS2CPacket";
        objectArray212[0] = ClientboundTrackedWaypointPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray212);
        Object[] objectArray213 = new Object[2];
        objectArray213[1] = "WorldBorderCenterChangedS2CPacket";
        objectArray213[0] = ClientboundSetBorderCenterPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray213);
        Object[] objectArray214 = new Object[2];
        objectArray214[1] = "WorldBorderInitializeS2CPacket";
        objectArray214[0] = ClientboundInitializeBorderPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray214);
        Object[] objectArray215 = new Object[2];
        objectArray215[1] = "WorldBorderInterpolateSizeS2CPacket";
        objectArray215[0] = ClientboundSetBorderLerpSizePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray215);
        Object[] objectArray216 = new Object[2];
        objectArray216[1] = "WorldBorderSizeChangedS2CPacket";
        objectArray216[0] = ClientboundSetBorderSizePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray216);
        Object[] objectArray217 = new Object[2];
        objectArray217[1] = "WorldBorderWarningBlocksChangedS2CPacket";
        objectArray217[0] = ClientboundSetBorderWarningDistancePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray217);
        Object[] objectArray218 = new Object[2];
        objectArray218[1] = "WorldBorderWarningTimeChangedS2CPacket";
        objectArray218[0] = ClientboundSetBorderWarningDelayPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray218);
        Object[] objectArray219 = new Object[2];
        objectArray219[1] = "WorldEventS2CPacket";
        objectArray219[0] = ClientboundLevelEventPacket.class;
        TeamS2CPacketPacketHelper.b(objectArray219);
        Object[] objectArray220 = new Object[2];
        objectArray220[1] = "WorldTimeUpdateS2CPacket";
        objectArray220[0] = ClientboundSetTimePacket.class;
        TeamS2CPacketPacketHelper.b(objectArray220);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

