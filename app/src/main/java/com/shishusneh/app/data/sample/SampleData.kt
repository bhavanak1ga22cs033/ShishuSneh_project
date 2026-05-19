package com.shishusneh.app.data.sample

import com.shishusneh.app.data.entity.FeedingTipEntity
import com.shishusneh.app.data.entity.MilestoneEntity
import com.shishusneh.app.data.entity.VaccinationRecordEntity
import java.time.LocalDate

data class VaccineTemplate(
    val name: String,
    val dueOffsetDays: Long,
    val diseasePrevented: String
)

object SampleData {
    val vaccinationSchedule = listOf(
        VaccineTemplate("BCG", 0, "Severe tuberculosis"),
        VaccineTemplate("OPV 0", 0, "Polio"),
        VaccineTemplate("Hepatitis B Birth Dose", 0, "Hepatitis B"),
        VaccineTemplate("OPV 1", 42, "Polio"),
        VaccineTemplate("Pentavalent 1", 42, "DPT, Hepatitis B, Hib"),
        VaccineTemplate("Rotavirus 1", 42, "Rotavirus diarrhoea"),
        VaccineTemplate("PCV 1", 42, "Pneumonia and meningitis"),
        VaccineTemplate("OPV 2", 70, "Polio"),
        VaccineTemplate("Pentavalent 2", 70, "DPT, Hepatitis B, Hib"),
        VaccineTemplate("Rotavirus 2", 70, "Rotavirus diarrhoea"),
        VaccineTemplate("OPV 3", 98, "Polio"),
        VaccineTemplate("Pentavalent 3", 98, "DPT, Hepatitis B, Hib"),
        VaccineTemplate("Rotavirus 3", 98, "Rotavirus diarrhoea"),
        VaccineTemplate("IPV", 98, "Polio"),
        VaccineTemplate("Measles-Rubella 1", 270, "Measles and rubella"),
        VaccineTemplate("JE 1", 270, "Japanese encephalitis in endemic areas"),
        VaccineTemplate("Vitamin A 1", 270, "Vitamin A deficiency"),
        VaccineTemplate("MMR", 270, "Measles, mumps and rubella"),
        VaccineTemplate("DPT Booster 1", 480, "Diphtheria, pertussis and tetanus"),
        VaccineTemplate("OPV Booster", 480, "Polio"),
        VaccineTemplate("Measles-Rubella 2", 480, "Measles and rubella")
    )

    fun vaccinesForDob(dob: LocalDate): List<VaccinationRecordEntity> =
        vaccinationSchedule.map { item ->
            VaccinationRecordEntity(
                vaccineName = item.name,
                dueDateEpochDay = dob.plusDays(item.dueOffsetDays).toEpochDay(),
                diseasePrevented = item.diseasePrevented
            )
        }

    val feedingTips = listOf(
        FeedingTipEntity(ageRangeMonths = "0-6", category = "Breastfeeding", tip = "Feed only breast milk for the first six months unless a health worker advises otherwise."),
        FeedingTipEntity(ageRangeMonths = "0-6", category = "Mother care", tip = "Drink clean water often and eat one extra meal while breastfeeding."),
        FeedingTipEntity(ageRangeMonths = "0-6", category = "Breastfeeding", tip = "Look for six or more wet nappies a day as a helpful sign of good milk intake."),
        FeedingTipEntity(ageRangeMonths = "6-12", category = "Complementary feeding", tip = "Start soft foods after six months while continuing breastfeeding."),
        FeedingTipEntity(ageRangeMonths = "6-12", category = "Complementary feeding", tip = "Offer mashed dal, rice, ragi porridge, banana, egg or seasonal vegetables in small portions."),
        FeedingTipEntity(ageRangeMonths = "6-12", category = "Hygiene", tip = "Wash hands before feeding and use clean cups and spoons."),
        FeedingTipEntity(ageRangeMonths = "0-12", category = "Reminder", tip = "If baby has fever, poor feeding or fast breathing, contact ASHA/ANM or a doctor quickly.")
    )

    val milestones = listOf(
        MilestoneEntity(title = "Responds to sound", description = "Turns or calms when hearing familiar voices.", targetStartWeek = 1, targetEndWeek = 8),
        MilestoneEntity(title = "Smiles socially", description = "Smiles back at mother or caregiver.", targetStartWeek = 6, targetEndWeek = 12),
        MilestoneEntity(title = "Holds head up", description = "Lifts and steadies head during tummy time.", targetStartWeek = 8, targetEndWeek = 16),
        MilestoneEntity(title = "Reaches for objects", description = "Tries to touch toys or mother's face.", targetStartWeek = 12, targetEndWeek = 20),
        MilestoneEntity(title = "Rolls over", description = "Rolls from tummy to back or back to tummy.", targetStartWeek = 16, targetEndWeek = 28),
        MilestoneEntity(title = "Sits with support", description = "Sits safely with support from caregiver.", targetStartWeek = 20, targetEndWeek = 32),
        MilestoneEntity(title = "Responds to name", description = "Looks when called by name.", targetStartWeek = 24, targetEndWeek = 40),
        MilestoneEntity(title = "Crawls or scoots", description = "Moves forward by crawling, scooting or rolling.", targetStartWeek = 28, targetEndWeek = 44),
        MilestoneEntity(title = "Stands with support", description = "Pulls to stand or stands while holding furniture.", targetStartWeek = 36, targetEndWeek = 52),
        MilestoneEntity(title = "Says simple sounds", description = "Uses sounds like ma, ba or da.", targetStartWeek = 36, targetEndWeek = 52)
    )
}
