package com.kelompok16.backend.config;

import com.kelompok16.backend.model.Achievement;
import com.kelompok16.backend.model.UnlockablePlant;
import com.kelompok16.backend.repository.AchievementRepository;
import com.kelompok16.backend.repository.UnlockablePlantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final AchievementRepository achievementRepository;
    private final UnlockablePlantRepository unlockablePlantRepository;

    @Bean
    CommandLineRunner initDatabase() {
        return args -> {
            initializeAchievements();
            initializeUnlockablePlants();
        };
    }

    private void initializeAchievements() {
        if (achievementRepository.count() > 0) {
            log.info("Achievements already seeded, skipping...");
            return;
        }

        List<Achievement> achievements = List.of(
                Achievement.builder()
                        .achievementKey("FIRST_ZOMBIE_KILL")
                        .name("First Blood")
                        .description("Kill your first zombie")
                        .iconPath("achievements/first_kill.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("KILL_100_ZOMBIES")
                        .name("Zombie Slayer")
                        .description("Kill 100 zombies in total")
                        .iconPath("achievements/zombie_slayer.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("KILL_500_ZOMBIES")
                        .name("Zombie Annihilator")
                        .description("Kill 500 zombies in total")
                        .iconPath("achievements/zombie_annihilator.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("SURVIVE_5_MINUTES")
                        .name("Survivor")
                        .description("Survive for 5 minutes in a single game")
                        .iconPath("achievements/survivor.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("SURVIVE_10_MINUTES")
                        .name("Endurance Master")
                        .description("Survive for 10 minutes in a single game")
                        .iconPath("achievements/endurance.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("COLLECT_1000_COINS")
                        .name("Coin Collector")
                        .description("Collect 1000 coins in total")
                        .iconPath("achievements/coin_collector.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("COLLECT_5000_COINS")
                        .name("Treasure Hunter")
                        .description("Collect 5000 coins in total")
                        .iconPath("achievements/treasure_hunter.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("FIRST_GAME")
                        .name("Welcome to the Garden")
                        .description("Complete your first game")
                        .iconPath("achievements/first_game.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("PLAY_10_GAMES")
                        .name("Dedicated Gardener")
                        .description("Play 10 games")
                        .iconPath("achievements/dedicated.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("PERFECT_DEFENSE")
                        .name("Perfect Defense")
                        .description("Complete a wave without losing any plants")
                        .iconPath("achievements/perfect.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("UNLOCK_ALL_PLANTS")
                        .name("Plant Master")
                        .description("Unlock all available plants")
                        .iconPath("achievements/plant_master.png")
                        .build(),
                Achievement.builder()
                        .achievementKey("NO_SUNFLOWER")
                        .name("Solar Independence")
                        .description("Win a game without planting any sunflowers")
                        .iconPath("achievements/solar_independence.png")
                        .build()
        );

        achievementRepository.saveAll(achievements);
        log.info("Seeded {} achievements", achievements.size());
    }

    private void initializeUnlockablePlants() {
        if (unlockablePlantRepository.count() > 0) {
            log.info("Unlockable plants already seeded, skipping...");
            return;
        }

        List<UnlockablePlant> plants = List.of(
                UnlockablePlant.builder()
                        .plantKey("CHERRY_BOMB")
                        .name("Cherry Bomb")
                        .description("Explodes in a 3x3 area, destroying all zombies within range")
                        .unlockCost(1000)
                        .iconPath("plants/cherry_bomb.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("JALAPENO")
                        .name("Jalapeno")
                        .description("Burns all zombies in a row with intense fire")
                        .unlockCost(1500)
                        .iconPath("plants/jalapeno.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("SQUASH")
                        .name("Squash")
                        .description("Jumps on and crushes nearby zombies")
                        .unlockCost(800)
                        .iconPath("plants/squash.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("THREEPEATER")
                        .name("Threepeater")
                        .description("Shoots peas in three lanes at once")
                        .unlockCost(1200)
                        .iconPath("plants/threepeater.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("GATLING_PEA")
                        .name("Gatling Pea")
                        .description("Shoots four peas at a time for rapid fire damage")
                        .unlockCost(2000)
                        .iconPath("plants/gatling_pea.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("CHOMPER")
                        .name("Chomper")
                        .description("Devours zombies whole, but takes time to chew")
                        .unlockCost(900)
                        .iconPath("plants/chomper.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("TALL_NUT")
                        .name("Tall-nut")
                        .description("A very tall wall that blocks vaulting zombies")
                        .unlockCost(700)
                        .iconPath("plants/tall_nut.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("PUMPKIN")
                        .name("Pumpkin")
                        .description("Protective shell that can be placed over other plants")
                        .unlockCost(1100)
                        .iconPath("plants/pumpkin.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("MAGNET_SHROOM")
                        .name("Magnet-shroom")
                        .description("Removes metal items from zombies like buckets and helmets")
                        .unlockCost(850)
                        .iconPath("plants/magnet_shroom.png")
                        .build(),
                UnlockablePlant.builder()
                        .plantKey("CACTUS")
                        .name("Cactus")
                        .description("Shoots spikes that can hit both ground and flying zombies")
                        .unlockCost(950)
                        .iconPath("plants/cactus.png")
                        .build()
        );

        unlockablePlantRepository.saveAll(plants);
        log.info("Seeded {} unlockable plants", plants.size());
    }
}
