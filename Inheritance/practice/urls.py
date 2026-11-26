from django.urls import path
from practice import views 

urlpatterns = [
    path("",views.index,name="index"),
    path("about/",views.about,name="about")
]