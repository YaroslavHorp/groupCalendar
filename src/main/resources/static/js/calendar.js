document.addEventListener('DOMContentLoaded', function() {
    var calendarEl = document.getElementById('calendar');

    var calendar = new FullCalendar.Calendar(calendarEl, {
        initialView: 'dayGridMonth',
        headerToolbar: {
            left: 'prev,next today',
            center: 'title',
            right: 'dayGridMonth,timeGridWeek,timeGridDay'
        },
        locale: 'pl',
        editable: true,
        selectable: true,

        events: '/api/events',

        select: function(info) {
            var title = prompt('Wpisz tytuł nowego wydarzenia:');
            if (title) {
                var eventData = {
                    title: title,
                    start: info.startStr,
                    end: info.endStr,
                    allDay: info.allDay
                };

                fetch('/api/events', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify(eventData)
                })
                    .then(response => response.json())
                    .then(data => {
                        calendar.addEvent({
                            id: data.id,
                            title: data.title,
                            start: data.start,
                            end: data.end,
                            allDay: data.allDay
                        });
                    })
                    .catch(error => console.error('Błąd podczas zapisywania wydarzenia:', error));
            }
            calendar.unselect();
        }
    });

    calendar.render();
});