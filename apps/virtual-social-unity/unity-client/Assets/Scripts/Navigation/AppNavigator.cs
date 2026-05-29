namespace VirtualSocialUnity.Navigation
{
    public sealed class AppNavigator
    {
        public string CurrentRoute { get; private set; } = Routes.Login;

        public void Go(string route)
        {
            CurrentRoute = route;
        }
    }
}
