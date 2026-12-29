package palamod.mixin;

import palamod.init.PalamodModBiomes;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements PalamodModBiomes.PalamodModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> palamod_dimensionTypeReference;
	@Unique
	private HolderGetter<MaterialRule> palamod_materialRuleLookup;

	@WrapMethod(method = "materialRule")
	public Holder<MaterialRule> materialRule(Operation<Holder<MaterialRule>> original) {
		Holder<MaterialRule> retval = original.call();
		if (this.palamod_dimensionTypeReference != null) {
			retval = Holder.direct(PalamodModBiomes.adaptMaterialRule(retval.value(), this.palamod_dimensionTypeReference, this.palamod_materialRuleLookup));
		}
		return retval;
	}

	@Override
	public void setpalamodReferences(Holder<DimensionType> dimensionType, HolderGetter<MaterialRule> materialRules) {
		this.palamod_dimensionTypeReference = dimensionType;
		this.palamod_materialRuleLookup = materialRules;
	}
}