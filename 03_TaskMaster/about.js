// jQuery for enhanced interactivity
$(document).ready(function () {
  // Add smooth scrolling to all links
  $("a").on("click", function (event) {
    if (this.hash !== "") {
      event.preventDefault();
      var hash = this.hash;
      $("html, body").animate(
        {
          scrollTop: $(hash).offset().top,
        },
        800,
        function () {
          window.location.hash = hash;
        }
      );
    }
  });

  // Add hover effect to feature icons
  $(".feature-icon").hover(
    function () {
      $(this).css({
        transform: "scale(1.1)",
        transition: "transform 0.3s ease",
      });
    },
    function () {
      $(this).css("transform", "scale(1)");
    }
  );

  // Add animation to technology icons
  $(".tech-item").hover(
    function () {
      $(this).find(".tech-icon").css({
        transform: "scale(1.2)",
        transition: "transform 0.3s ease",
      });
    },
    function () {
      $(this).find(".tech-icon").css("transform", "scale(1)");
    }
  );

  // Add fade-in effect to sections
  $(".project-info, .authors-table, .row.mb-5").hide().fadeIn(1000);
});

// --- dark mode identical to index ---
const aboutDark = {
  initDarkMode() {
    const isDark = localStorage.getItem("darkMode") === "true";
    if (isDark) this.enableDarkMode();
    $("#themeToggle").on("click", () => this.toggleDarkMode());
  },

  toggleDarkMode() {
    if ($("body").hasClass("dark-mode")) {
      this.disableDarkMode();
    } else {
      this.enableDarkMode();
    }
  },

  enableDarkMode() {
    $("body").addClass("dark-mode");
    $("#themeToggle").html('<i class="fas fa-sun"></i>');
    localStorage.setItem("darkMode", "true");
  },

  disableDarkMode() {
    $("body").removeClass("dark-mode");
    $("#themeToggle").html('<i class="fas fa-moon"></i>');
    localStorage.setItem("darkMode", "false");
  },
};

$(document).ready(() => {
  aboutDark.initDarkMode();
});
